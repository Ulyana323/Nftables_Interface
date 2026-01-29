package ru.selezneva.nftables.Controller.Parsing.enums;

public enum TableName {
    FILTER(""),
    NAT(""),
    MANGLE(""),
    RAW(""),
    SECURITY(""),
    CUSTOM(" ");
    public String getName() {
        return name;
    }

    private final String name;

    TableName(String name) {
        this.name = name;
    }

}
