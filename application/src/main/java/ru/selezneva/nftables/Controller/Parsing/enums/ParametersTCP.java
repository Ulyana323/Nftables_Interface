package ru.selezneva.nftables.Controller.Parsing.enums;

public enum ParametersTCP {
    SOURCE_PORT("--sport"),
    DEST_PORT("--dport"),
    TCP_FLAGS("--tcp-flags"),
    SYN("--syn"),
    OPTION("--tcp-option");

    public String getCriterion() {
        return criterion;
    }

    private final String criterion;

    ParametersTCP(String command) {
        this.criterion = command;
    }
}
