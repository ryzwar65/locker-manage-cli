package com.anwar.locker.cli.handlers;

import com.anwar.locker.cli.Command;
import com.anwar.locker.domain.Locker;
import com.anwar.locker.service.LockerService;
import com.anwar.locker.service.SessionService;

import java.util.ArrayList;
import java.util.List;

public class StatusHandler implements Command {

    private final SessionService session;
    private final LockerService lockers;

    public StatusHandler(SessionService session, LockerService lockers) {
        this.session = session;
        this.lockers = lockers;
    }

    @Override
    public String getName() { return "status"; }

    @Override
    public String execute(String[] args) {
        String userName = session.requireCurrentUser().getName();
        List<Locker> assigned = lockers.findAssignedTo(userName);
        List<Locker> queued = lockers.findQueuedFor(userName);

        List<String> lines = new ArrayList<>();
        lines.add("Assigned lockers:");
        if (assigned.isEmpty()) {
            lines.add("  (none)");
        } else {
            for (int i = 0; i < assigned.size(); i++) {
                lines.add((i + 1) + ". " + assigned.get(i).getId());
            }
        }

        lines.add("");
        lines.add("Waiting queues:");
        if (queued.isEmpty()) {
            lines.add("  (none)");
        } else {
            for (Locker l : queued) {
                int pos = l.getQueue().indexOf(userName) + 1;
                lines.add(l.getId() + " -> position " + pos);
            }
        }

        return String.join("\n", lines);
    }
}
