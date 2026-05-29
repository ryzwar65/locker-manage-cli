package com.anwar.locker.cli;

public class ParsedCommand {
    public final String name;
    public final String[] args;

    public ParsedCommand(String name, String[] args) {
        this.name = name;
        this.args = args;
    }
}
