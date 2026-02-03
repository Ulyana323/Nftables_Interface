package ru.selezneva.nftables.Controller.Operations.enums;

public enum ParametersTransportProtocol {
    TCP_SOURCE_PORT("--protocol tcp --sport"),
    TCP_DEST_PORT("--protocol tcp --dport"),
    TCP_FLAGS("--protocol tcp --tcp-flags"),
    SYN("--protocol tcp --syn"),
    OPTION("--protocol tcp --tcp-option"),
    ICMP_TYPE("--icmp-type"),
    UDP_SOURCE_PORT("--protocol udp --sport"),
    UDP_DEST_PORT("--protocol udp --dport"),
    TCP_MULTUPORT_SP("-m multiport --source-port"),
    TCP_MULTUPORT_DP("-m multiport --destination-port"),
    UDP_MULTUPORT_SP("-m multiport --source-port"),
    UDP_MULTUPORT_DP("-m multiport --destination-port");

    public String getCriterion() {
        return criterion;
    }

    private final String criterion;

    ParametersTransportProtocol(String command) {
        this.criterion = command;
    }
}
