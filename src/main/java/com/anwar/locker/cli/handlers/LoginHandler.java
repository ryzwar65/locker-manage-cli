package com.anwar.locker.cli.handlers;

import com.anwar.locker.cli.Command;
import com.anwar.locker.domain.User;
import com.anwar.locker.exception.ValidationException;
import com.anwar.locker.service.LockerService;
import com.anwar.locker.service.LoginResult;
import com.anwar.locker.service.SessionService;

import java.util.ArrayList;
import java.util.List;

public class LoginHandler implements Command {

    private final SessionService session;
    private final LockerService lockers;

    public LoginHandler(SessionService session, LockerService lockers) {
        this.session = session;
        this.lockers = lockers;
    }

    @Override
    public String getName() { return "login"; }

    @Override
    public String execute(String[] args) {
        if (args.length != 1) {
            throw new ValidationException("Usage: login <user>");
        }
        LoginResult result = session.login(args[0]);
        List<String> lines = new ArrayList<>(result.notifications);
        lines.add("Hello, " + result.user.getName() + "!");

        if (result.user.isAdmin()) {
            lines.add("You have access to locker management.");
        } else {
            int assigned = lockers.findAssignedTo(result.user.getName()).size();
            lines.add(assigned == 0
                    ? "You do not have any lockers assigned."
                    : "You have " + assigned + " locker(s) assigned. Type 'status' for details.");
        }
        return String.join("\n", lines);
    }
}
