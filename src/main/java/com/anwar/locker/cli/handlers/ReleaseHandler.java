
package com.anwar.locker.cli.handlers;

import com.anwar.locker.cli.Command;
import com.anwar.locker.exception.ValidationException;
import com.anwar.locker.service.LockerService;
import com.anwar.locker.service.ReleaseResult;
import com.anwar.locker.service.SessionService;

public class ReleaseHandler implements Command {

    private final SessionService session;
    private final LockerService lockers;

    public ReleaseHandler(SessionService session, LockerService lockers) {
        this.session = session;
        this.lockers = lockers;
    }

    @Override
    public String getName() { return "release"; }

    @Override
    public String execute(String[] args) {
        if (args.length != 1) {
            throw new ValidationException("Usage: release <locker-id>");
        }
        String userName = session.requireCurrentUser().getName();
        ReleaseResult result = lockers.release(args[0], userName);
        if (result.reassignedTo != null) {
            return "Locker " + result.locker.getId() + " has been released and reassigned to " + result.reassignedTo + ".";
        }
        return "Locker " + result.locker.getId() + " has been released.";
    }
}
