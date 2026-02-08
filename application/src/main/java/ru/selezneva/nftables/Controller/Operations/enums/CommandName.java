package ru.selezneva.nftables.Controller.Operations.enums;

public enum CommandName {
    APPEND("-A"),
    DELETE("-D"),
    REPLACE("-R"),
    INSERT("-I"),
    LIST(" -L "),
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

    CommandName(String command) {
        this.command = command;
    }
}
