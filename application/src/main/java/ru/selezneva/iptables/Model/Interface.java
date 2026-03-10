package ru.selezneva.iptables.Model;

import lombok.Getter;

public class Interface implements IptableNode {
    @Getter
    private final String interfaceName;

    public Interface(String chainName) {
        this.interfaceName = chainName;
    }

}
