package com.anwar.locker.service;

import com.anwar.locker.domain.Locker;
import com.anwar.locker.exception.*;
import com.anwar.locker.storage.InMemoryStore;

import java.util.List;
import java.util.stream.Collectors;

public class LockerService {

    private final InMemoryStore store;
    private final UserService userService;

    public LockerService(InMemoryStore store, UserService userService) {
        this.store = store;
        this.userService = userService;
    }

    public Locker register(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new ValidationException("Locker id must not be empty.");
        }
        if (store.lockers.containsKey(id)) {
            throw new ConflictException("Locker " + id + " is already registered.");
        }
        Locker locker = new Locker(id);
        store.lockers.put(id, locker);
        return locker;
    }

    public List<Locker> list() {
        return List.copyOf(store.lockers.values());
    }

    public List<Locker> findAssignedTo(String userName) {
        return store.lockers.values().stream()
                .filter(l -> l.isReservedBy(userName))
                .collect(Collectors.toList());
    }

    public List<Locker> findQueuedFor(String userName) {
        return store.lockers.values().stream()
                .filter(l -> l.isInQueue(userName))
                .collect(Collectors.toList());
    }

    public Locker reserve(String lockerId, String userName) {
        Locker locker = requireLocker(lockerId);
        if (locker.getReservedBy() != null) {
            throw new ConflictException(
                    "Locker " + lockerId + " is already reserved by " + locker.getReservedBy() + ".");
        }
        locker.setReservedBy(userName);
        return locker;
    }

    public ReleaseResult release(String lockerId, String userName) {
        Locker locker = requireLocker(lockerId);
        if (!locker.isReservedBy(userName)) {
            throw new ConflictException("Locker " + lockerId + " is not assigned to you.");
        }

        String nextUser = locker.getQueue().isEmpty() ? null : locker.getQueue().remove(0);
        locker.setReservedBy(nextUser);

        if (nextUser != null) {
            userService.findOrCreate(nextUser)
                    .addNotification("Locker " + lockerId + " has been assigned to you (auto-assigned from queue).");
        }

        return new ReleaseResult(locker, nextUser);
    }

    private Locker requireLocker(String id) {
        Locker locker = store.lockers.get(id);
        if (locker == null) {
            throw new NotFoundException("Locker " + id + " does not exist.");
        }
        return locker;
    }
}
