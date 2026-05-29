
package com.anwar.locker.cli.handlers;

import com.anwar.locker.cli.Command;
import com.anwar.locker.service.SessionService;

public class LogoutHandler implements Command {

    private final SessionService session;

    public LogoutHandler(SessionService session) {
        this.session = session;
    }

    @Override
    public String getName() { return "logout"; }

    @Override
    public String execute(String[] args) {
        return "Goodbye, " + session.logout().getName() + "!";
    }
}
