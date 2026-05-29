package com.anwar.locker.service;

import com.anwar.locker.domain.Locker;
import com.anwar.locker.exception.*;
import com.anwar.locker.storage.InMemoryStore;

import java.util.List;
import java.util.stream.Collectors;

public class QueueService {

    private final InMemoryStore store;

    public QueueService(InMemoryStore store) {
        this.store = store;
    }

    public int join(String lockerId, String userName) {
        Locker locker = requireLocker(lockerId);
        if (locker.getReservedBy() == null) {
            throw new ConflictException(
                    "Locker " + lockerId + " is available — reserve it directly instead of queueing.");
        }
        if (locker.isReservedBy(userName)) {
            throw new ConflictException("You already hold locker " + lockerId + ".");
        }
        if (locker.isInQueue(userName)) {
            throw new ConflictException("You are already in the queue for locker " + lockerId + ".");
        }
        locker.getQueue().add(userName);
        return locker.getQueue().size(); // 1-indexed position
    }

    public Integer positionOf(String lockerId, String userName) {
        Locker locker = store.lockers.get(lockerId);
        if (locker == null) return null;
        int idx = locker.getQueue().indexOf(userName);
        return idx == -1 ? null : idx + 1;
    }

    private Locker requireLocker(String id) {
        Locker locker = store.lockers.get(id);
        if (locker == null) {
            throw new NotFoundException("Locker " + id + " does not exist.");
        }
        return locker;
    }
}
