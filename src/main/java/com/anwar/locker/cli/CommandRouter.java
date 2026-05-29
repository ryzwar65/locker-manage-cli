package com.anwar.locker.cli;

import java.util.LinkedHashMap;
import java.util.Map;

public class CommandRouter {

    private final Map<String, Command> commands = new LinkedHashMap<>();

    public void register(Command command) {
        commands.put(command.getName(), command);
    }

    public String dispatch(String name, String[] args) {
        Command command = commands.get(name);
        if (command == null) {
            return "Unknown command: '" + name + "'. Type 'help' to see available commands.";
        }
        return command.execute(args);
    }
}
