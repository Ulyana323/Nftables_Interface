package ru.selezneva.nftables.Controller.Parsing.enums;

public enum ChainName {
    INPUT("INPUT"),
    OUTPUT("OUTPUT"),
    FORWARD("FORWARD"),
    PREROUTING("PREROUTING"),
    POSTROUTING("POSTROUTING"),

    CUSTOM(" ");


    public String getName() {
        return name;
    }

    private final String name;

    ChainName(String name) {
        this.name = name;
    }
}
