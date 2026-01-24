package ru.selezneva.nftables.Controller.Parsing.enums;

public enum ParametersUDP {
    SOURCE_PORT("--sport"),
    DEST_PORT("--dport");
    public String getCriterion() {
        return criterion;
    }

    private final String criterion;

    ParametersUDP(String command) {
        this.criterion = command;
    }
}
