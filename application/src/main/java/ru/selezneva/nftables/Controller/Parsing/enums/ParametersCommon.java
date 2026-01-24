package ru.selezneva.nftables.Controller.Parsing.enums;

public enum ParametersCommon {
    PROTOCOL("-P"),
    SOURCE_IP("-S"),
    DEST_IP("-D"),
    IN_INTERFACE("--in-interface"),
    OUT_INTERFACE("--out-interface"),
    FRAGMENT("--fragment"),
    GOTO_CHAIN("-g");

    public String getCriterion() {
        return criterion;
    }

    private final String criterion;

    ParametersCommon(String command) {
        this.criterion = command;
    }


}
