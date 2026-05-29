package com.anwar.locker;

import com.anwar.locker.cli.CommandParser;
import com.anwar.locker.cli.CommandRouter;
import com.anwar.locker.cli.ParsedCommand;
import com.anwar.locker.cli.handlers.*;
import com.anwar.locker.exception.AppException;
import com.anwar.locker.service.*;
import com.anwar.locker.storage.InMemoryStore;

public class App {

    public final InMemoryStore store = new InMemoryStore();
    public final UserService userService = new UserService(store);
    public final SessionService session = new SessionService(userService);
    public final LockerService lockers = new LockerService(store, userService);
    public final QueueService queues = new QueueService(store);
    private final CommandParser parser = new CommandParser();
    private final CommandRouter router = new CommandRouter();

    public App() {
        router.register(new LoginHandler(session, lockers));
        router.register(new LogoutHandler(session));
        router.register(new AddLockerHandler(session, lockers));
        router.register(new ListLockersHandler(lockers));
        router.register(new ReserveHandler(session, lockers));
        router.register(new ReleaseHandler(session, lockers));
        router.register(new QueueHandler(session, queues));
        router.register(new StatusHandler(session, lockers));
        router.register(new HelpHandler());
    }

    /**
     * Process a single line of input.
     * Returns the output string, or null if the line was blank (no output).
     */
    public String run(String input) {
        ParsedCommand parsed = parser.parse(input);
        if (parsed == null) return null;

        try {
            return router.dispatch(parsed.name, parsed.args);
        } catch (AppException e) {
            return "Error: " + e.getMessage();
        }
    }
}
