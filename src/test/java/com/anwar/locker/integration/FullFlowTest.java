package com.anwar.locker.integration;


import org.junit.jupiter.api.Test;

import com.anwar.locker.App;

import static org.junit.jupiter.api.Assertions.*;

class FullFlowTest {

    @Test
    void reproducesAssignmentExampleSession() {
        App app = new App();

        assertTrue(app.run("login admin").contains("Hello, admin!"));
        assertEquals("Locker A101 has been registered.", app.run("add-locker A101"));
        assertEquals("Goodbye, admin!", app.run("logout"));

        assertTrue(app.run("login Alice").contains("Hello, Alice!"));
        assertEquals("Locker A101 has been reserved for you.", app.run("reserve A101"));
        assertTrue(app.run("status").contains("1. A101"));
    }

    @Test
    void nonAdminCannotAddLocker() {
        App app = new App();
        app.run("login Alice");
        assertTrue(app.run("add-locker A1").contains("Only admin"));
    }

    @Test
    void blankInputIsIgnored() {
        App app = new App();
        assertNull(app.run(""));
        assertNull(app.run("   "));
    }

    @Test
    void unknownCommandReturnsError() {
        App app = new App();
        assertTrue(app.run("foobar").contains("Unknown command: 'foobar'"));
    }

    @Test
    void queueAutoAssignAndNotificationOnNextLogin() {
        App app = new App();

        app.run("login admin");
        app.run("add-locker A101");
        app.run("logout");

        app.run("login Alice");
        app.run("reserve A101");
        app.run("logout");

        app.run("login Bob");
        assertTrue(app.run("queue A101").contains("position 1"));
        assertTrue(app.run("status").contains("A101 -> position 1"));
        app.run("logout");

        app.run("login Alice");
        String releaseMsg = app.run("release A101");
        assertTrue(releaseMsg.contains("reassigned to Bob"), "Expected reassignment message, got: " + releaseMsg);
        app.run("logout");

        String bobLogin = app.run("login Bob");
        assertTrue(bobLogin.contains("Locker A101 has been assigned to you"), "Expected notification, got: " + bobLogin);
        assertTrue(bobLogin.contains("Hello, Bob!"));

        assertTrue(app.run("status").contains("1. A101"));
    }

    @Test
    void reservingAlreadyReservedLockerFails() {
        App app = new App();
        app.run("login admin");
        app.run("add-locker A1");
        app.run("logout");

        app.run("login Alice");
        app.run("reserve A1");
        app.run("logout");

        app.run("login Bob");
        assertTrue(app.run("reserve A1").contains("already reserved by Alice"));
    }

    @Test
    void joiningQueueTwiceFails() {
        App app = new App();
        app.run("login admin");
        app.run("add-locker A1");
        app.run("logout");

        app.run("login Alice");
        app.run("reserve A1");
        app.run("logout");

        app.run("login Bob");
        assertTrue(app.run("queue A1").contains("position 1"));
        assertTrue(app.run("queue A1").contains("already in the queue"));
    }

    @Test
    void listLockersShowsMixedStatuses() {
        App app = new App();
        app.run("login admin");
        app.run("add-locker A1");
        app.run("add-locker A2");
        app.run("logout");

        app.run("login Alice");
        app.run("reserve A2");

        String out = app.run("list-lockers");
        assertTrue(out.contains("A1 - AVAILABLE"));
        assertTrue(out.contains("A2 - RESERVED by Alice"));
    }

    @Test
    void releaseWithoutHoldingReturnsError() {
        App app = new App();
        app.run("login admin");
        app.run("add-locker A1");
        app.run("logout");

        app.run("login Alice");
        assertTrue(app.run("release A1").contains("not assigned to you"));
    }

    @Test
    void commandsRequiringLoginFailWhenLoggedOut() {
        App app = new App();
        assertTrue(app.run("reserve A1").contains("must be logged in"));
        assertTrue(app.run("status").contains("must be logged in"));
    }
}
