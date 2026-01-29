package ru.selezneva.nftables.Controller.Parsing.enums;

public enum ParametersTCP {
    SOURCE_PORT("--protocol tcp --sport"),
    DEST_PORT("--protocol tcp --dport"),
    TCP_FLAGS("--protocol tcp --tcp-flags"),
    SYN("--protocol tcp --syn"),
    OPTION("--protocol tcp --tcp-option");

    public String getCriterion() {
        return criterion;
    }

    private final String criterion;

    ParametersTCP(String command) {
        this.criterion = command;
    }
}
