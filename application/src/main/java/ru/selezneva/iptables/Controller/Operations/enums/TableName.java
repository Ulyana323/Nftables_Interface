package ru.selezneva.iptables.Controller.Operations.enums;

/**
 * Перечисление имен таблиц.
 */
public enum TableName {
    filter(""),
    nat(""),
    mangle(""),
    RAW(""),
    SECURITY(""),
    CUSTOM(" ");

    private final String name;

    TableName(final String name) {
        this.name = name;
    }

    /**
     * Имя получить.
     * @return имя
     */
    public String getName() {
        return name;
    }

}
