
package com.anwar.locker.cli.handlers;

import com.anwar.locker.cli.Command;
import com.anwar.locker.exception.ValidationException;
import com.anwar.locker.service.LockerService;
import com.anwar.locker.service.SessionService;

public class ReserveHandler implements Command {

    private final SessionService session;
    private final LockerService lockers;

    public ReserveHandler(SessionService session, LockerService lockers) {
        this.session = session;
        this.lockers = lockers;
    }

    @Override
    public String getName() { return "reserve"; }

    @Override
    public String execute(String[] args) {
        if (args.length != 1) {
            throw new ValidationException("Usage: reserve <locker-id>");
        }
        String userName = session.requireCurrentUser().getName();
        return "Locker " + lockers.reserve(args[0], userName).getId() + " has been reserved for you.";
    }
}
