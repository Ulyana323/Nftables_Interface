package ru.selezneva.iptables.Controller.Operations.enums;

import lombok.Getter;

/**
 * Перечисление транспортных протоколов.
 */
@Getter
public enum TransportProtocol {
    tcp("tcp"),
    udp("udp"),
    icmp("icmp");

    private final String name;

    TransportProtocol(final String name) {
        this.name = name;
    }
}
