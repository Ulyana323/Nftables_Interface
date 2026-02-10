package ru.selezneva.nftables.Controller.Operations.enums;

public enum ParametersSpecial {
    LIMIT(" -m --limit "),
    LIMIT_BURST(" -m --limit-burst "),
    MAC_SOURCE(" -m mac --mac-source "),
    STATE( " -m state --state "),
    TOS(" -m tos --tos "),
    TTL(" -m ttl --ttl ");

    public String getCriterion() {
        return criterion;
    }

    private final String criterion;

    ParametersSpecial(String command) {
        this.criterion = command;
    }
}
