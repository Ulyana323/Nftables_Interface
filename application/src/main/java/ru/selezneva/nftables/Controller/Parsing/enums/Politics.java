package ru.selezneva.nftables.Controller.Parsing.enums;

public enum Politics {
    ACCEPT("iptables"),
    DROP("ip6tables"),
    ARPTABLES("arptables"),
    EBTABLES("ebtables");
    public String getName() {
        return name;
    }

    private final String name;

    Politics(String name) {
        this.name = name;
    }
}
