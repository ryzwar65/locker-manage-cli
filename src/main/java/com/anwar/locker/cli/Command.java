package com.anwar.locker.cli;

public interface Command {
    String getName();
    String execute(String[] args);
}
