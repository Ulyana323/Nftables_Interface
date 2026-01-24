package ru.selezneva.nftables.Controller.Parsing.enums;

public enum ParametersOptional {
    //todo перед этими критериями всегда -m!!!!!!
    LIMIT("--limit"),
    LIMIT_BURST("--limit-burst"),
    MAC_SOURCE("-m mac --mac-source"),
    MULTUPORT_SP("-m multiport --source-port"),
    MULTUPORT_DP("-m multiport --destination-port"),
    MULTUPORT_P("-m multiport --port"),
    STATE("-m state --state"),
    TOS("-m tos --tos"),
    TTL("-m ttl --ttl");

    public String getCriterion() {
        return criterion;
    }

    private final String criterion;

    ParametersOptional(String command) {
        this.criterion = command;
    }
}
