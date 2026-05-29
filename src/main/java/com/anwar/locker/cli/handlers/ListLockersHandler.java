package com.anwar.locker.cli.handlers;

import com.anwar.locker.domain.Locker;
import com.anwar.locker.domain.LockerStatus;
import com.anwar.locker.service.LockerService;
import com.anwar.locker.cli.Command;

import java.util.List;
import java.util.stream.Collectors;

public class ListLockersHandler implements Command {

    private final LockerService lockers;

    public ListLockersHandler(LockerService lockers) {
        this.lockers = lockers;
    }

    @Override
    public String getName() { return "list-lockers"; }

    @Override
    public String execute(String[] args) {
        List<Locker> all = lockers.list();
        if (all.isEmpty()) return "No lockers registered yet.";

        return all.stream()
                .map(l -> l.getStatus() == LockerStatus.AVAILABLE
                        ? l.getId() + " - AVAILABLE"
                        : l.getId() + " - RESERVED by " + l.getReservedBy())
                .collect(Collectors.joining("\n"));
    }
}
