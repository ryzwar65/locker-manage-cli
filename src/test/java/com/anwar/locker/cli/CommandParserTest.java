package com.anwar.locker.cli;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


class CommandParserTest {

    private final CommandParser parser = new CommandParser();

    @Test
    void returnsNullForEmptyInput() {
        assertNull(parser.parse(""));
        assertNull(parser.parse("   "));
        assertNull(parser.parse(null));
    }

    @Test
    void parsesCommandWithNoArgs() {
        ParsedCommand cmd = parser.parse("logout");
        assertEquals("logout", cmd.name);
        assertEquals(0, cmd.args.length);
    }

    @Test
    void parsesCommandWithOneArg() {
        ParsedCommand cmd = parser.parse("login Alice");
        assertEquals("login", cmd.name);
        assertArrayEquals(new String[]{"Alice"}, cmd.args);
    }

    @Test
    void parsesCommandWithMultipleArgs() {
        ParsedCommand cmd = parser.parse("foo a b c");
        assertEquals("foo", cmd.name);
        assertArrayEquals(new String[]{"a", "b", "c"}, cmd.args);
    }

    @Test
    void lowercasesCommandName() {
        ParsedCommand cmd = parser.parse("LOGIN Alice");
        assertEquals("login", cmd.name);
    }

    @Test
    void preservesCaseInArgs() {
        ParsedCommand cmd = parser.parse("login AdminBob");
        assertArrayEquals(new String[]{"AdminBob"}, cmd.args);
    }

    @Test
    void collapsesExtraWhitespace() {
        ParsedCommand cmd = parser.parse("  login    Alice  ");
        assertEquals("login", cmd.name);
        assertArrayEquals(new String[]{"Alice"}, cmd.args);
    }
}
