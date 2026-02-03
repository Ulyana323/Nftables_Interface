package ru.selezneva.nftables.Controller.Operations.enums;

import lombok.Getter;

@Getter
public enum TransportProtocol {
    tcp("tcp"),
    udp("udp"),
    icmp("icmp");

    private final String name;

    TransportProtocol(String name) {
        this.name = name;
    }
}
