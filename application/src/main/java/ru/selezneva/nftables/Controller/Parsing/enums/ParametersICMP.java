package ru.selezneva.nftables.Controller.Parsing.enums;

public enum ParametersICMP{
    ICMP_TYPE("--icmp-type");
    public String getCriterion() {
        return criterion;
    }

    private final String criterion;

    ParametersICMP(String command) {
        this.criterion = command;
    }
}
