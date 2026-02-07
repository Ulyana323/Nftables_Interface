package ru.selezneva.nftables.Model;

import lombok.Getter;

public class Interface implements IptableNode {
    @Getter
    private final String interfaceName;

    public Interface(String chainName) {
        this.interfaceName = chainName;
    }

    @Override
    public String render() {
        return null;
    }

    @Override
    public int countNodes() {
        return 0;
    }

    @Override
    public void addChild() {

    }
}
