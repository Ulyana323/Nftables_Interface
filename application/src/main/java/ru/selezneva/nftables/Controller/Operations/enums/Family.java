package ru.selezneva.nftables.Controller.Operations.enums;

public enum Family {
    IPTABLES("iptables"),
    IP6TABLES("ip6tables"),
    ARPTABLES("arptables"),
    EBTABLES("ebtables");
    public String getName() {
        return name;
    }

    private final String name;

    Family(String name) {
        this.name = name;
    }
}
