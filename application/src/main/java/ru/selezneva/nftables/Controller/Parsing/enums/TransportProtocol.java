package ru.selezneva.nftables.Controller.Parsing.enums;

import lombok.Getter;

@Getter
public enum TransportProtocol {
    TCP("tcp"),
    UDP("udp"),
    ICMP("icmp");

    private final String name;

    TransportProtocol(String name) {
        this.name = name;
    }
}
