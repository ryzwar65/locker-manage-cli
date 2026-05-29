package com.anwar.locker.cli.handlers;

import com.anwar.locker.domain.Locker;
import com.anwar.locker.domain.User;
import com.anwar.locker.exception.ValidationException;
import com.anwar.locker.service.LockerService;
import com.anwar.locker.service.SessionService;
import com.anwar.locker.cli.Command;

public class AddLockerHandler implements Command {

    private final SessionService session;
    private final LockerService lockers;

    public AddLockerHandler(SessionService session, LockerService lockers) {
        this.session = session;
        this.lockers = lockers;
    }

    @Override
    public String getName() { return "add-locker"; }

    @Override
    public String execute(String[] args) {
        if (args.length != 1) {
            throw new ValidationException("Usage: add-locker <locker-id>");
        }
        session.requireAdmin();
        return "Locker " + lockers.register(args[0]).getId() + " has been registered.";
    }

}
