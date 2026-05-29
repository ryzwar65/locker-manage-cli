package com.anwar.locker.service;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.anwar.locker.domain.LockerStatus;
import com.anwar.locker.exception.ConflictException;
import com.anwar.locker.exception.NotFoundException;
import com.anwar.locker.exception.ValidationException;
import com.anwar.locker.storage.InMemoryStore;

import static org.junit.jupiter.api.Assertions.*;

class LockerServiceTest {

    private InMemoryStore store;
    private UserService users;
    private LockerService lockers;

    @BeforeEach
    void setUp() {
        store = new InMemoryStore();
        users = new UserService(store);
        lockers = new LockerService(store, users);
    }

    @Nested
    class Register {
        @Test
        void createsNewLocker() {
            var locker = lockers.register("A101");
            assertEquals("A101", locker.getId());
            assertEquals(LockerStatus.AVAILABLE, locker.getStatus());
        }

        @Test
        void rejectsDuplicateId() {
            lockers.register("A101");
            assertThrows(ConflictException.class, () -> lockers.register("A101"));
        }

        @Test
        void rejectsEmptyId() {
            assertThrows(ValidationException.class, () -> lockers.register(""));
            assertThrows(ValidationException.class, () -> lockers.register("   "));
        }
    }

    @Nested
    class Reserve {
        @Test
        void reservesAvailableLocker() {
            lockers.register("A101");
            var locker = lockers.reserve("A101", "Alice");
            assertEquals("Alice", locker.getReservedBy());
            assertEquals(LockerStatus.RESERVED, locker.getStatus());
        }

        @Test
        void throwsWhenLockerNotFound() {
            assertThrows(NotFoundException.class, () -> lockers.reserve("X", "Alice"));
        }

        @Test
        void throwsWhenAlreadyReserved() {
            lockers.register("A101");
            lockers.reserve("A101", "Alice");
            assertThrows(ConflictException.class, () -> lockers.reserve("A101", "Bob"));
        }
    }

    @Nested
    class Release {
        @Test
        void releasesLockerHeldByUser() {
            lockers.register("A101");
            lockers.reserve("A101", "Alice");

            ReleaseResult result = lockers.release("A101", "Alice");
            assertNull(result.reassignedTo);
            assertEquals(LockerStatus.AVAILABLE, result.locker.getStatus());
        }

        @Test
        void throwsWhenUserDoesNotHoldLocker() {
            lockers.register("A101");
            lockers.reserve("A101", "Alice");
            assertThrows(ConflictException.class, () -> lockers.release("A101", "Bob"));
        }

        @Test
        void autoAssignsNextQueuedUserAndNotifies() {
            lockers.register("A101");
            lockers.reserve("A101", "Alice");

            store.lockers.get("A101").getQueue().add("Bob");
            store.lockers.get("A101").getQueue().add("Carol");
            users.findOrCreate("Bob");

            ReleaseResult result = lockers.release("A101", "Alice");
            assertEquals("Bob", result.reassignedTo);
            assertEquals("Bob", result.locker.getReservedBy());
            assertEquals(1, result.locker.getQueue().size());
            assertEquals("Carol", result.locker.getQueue().get(0));

            assertEquals(1, users.find("Bob").get().getPendingNotifications().size());
            assertTrue(users.find("Bob").get().getPendingNotifications().get(0).contains("A101"));
        }
    }

    @Nested
    class FindAssigned {
        @Test
        void listsLockersReservedByUser() {
            lockers.register("A1");
            lockers.register("A2");
            lockers.reserve("A1", "Alice");
            lockers.reserve("A2", "Bob");

            var result = lockers.findAssignedTo("Alice");
            assertEquals(1, result.size());
            assertEquals("A1", result.get(0).getId());
        }

        @Test
        void listsLockersQueuedForUser() {
            lockers.register("A1");
            lockers.reserve("A1", "Alice");
            store.lockers.get("A1").getQueue().add("Bob");

            var result = lockers.findQueuedFor("Bob");
            assertEquals(1, result.size());
            assertEquals("A1", result.get(0).getId());
        }
    }
}
