package com.anwar.locker.cli.handlers;

import com.anwar.locker.cli.Command;

public class HelpHandler implements Command {

    @Override
    public String getName() { return "help"; }

    @Override
    public String execute(String[] args) {
        return String.join("\n",
                "Available commands:",
                "  login <user>             - Log in (auto-creates user if new)",
                "  logout                   - End current session",
                "  add-locker <locker-id>   - Register a new locker (admin only)",
                "  list-lockers             - Show all lockers and their status",
                "  reserve <locker-id>      - Reserve an available locker",
                "  release <locker-id>      - Release a locker assigned to you",
                "  queue <locker-id>        - Join the queue for a reserved locker",
                "  status                   - Show your assigned lockers and queue positions",
                "  help                     - Show this help",
                "  exit                     - Quit the application"
        );
    }
}
