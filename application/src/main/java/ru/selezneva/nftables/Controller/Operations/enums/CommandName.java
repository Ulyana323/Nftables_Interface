package ru.selezneva.nftables.Controller.Operations.enums;

/**
 * Флаги для команд.
 */
public enum CommandName {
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
    private final String command;
    CommandName(final String command) {
        this.command = command;
    }

    /**
     * Получить значение.
     * @return  флаг параметра для команды
     */
    public String getCommand() {
        return command;
    }

}
