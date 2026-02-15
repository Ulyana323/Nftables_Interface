package ru.selezneva.nftables.Controller.Operations.enums;

public enum TableName {
    filter(""),
    nat(""),
    mangle(""),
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
