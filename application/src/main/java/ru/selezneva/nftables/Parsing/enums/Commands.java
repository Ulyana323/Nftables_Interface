package ru.selezneva.nftables.Parsing.enums;

public enum Commands {
    APPEND("-A"),
    DELETE("-D"),
    REPLACE("-R"),
    INSERT("-I"),
    LIST("-L"),
    FLUSH("-F"),
    ZERO("-Z"),
    NEW_CHAIN("-N"),
    DELETE_CHAIN("-X"),
    POLICY("-P"),
    RENAME_CHAIN("-E");

    public String getCommand() {
        return command;
    }

    private final String command;

    Commands(String command) {
        this.command = command;
    }
}
