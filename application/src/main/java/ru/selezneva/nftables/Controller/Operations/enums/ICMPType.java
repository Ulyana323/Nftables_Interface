package ru.selezneva.nftables.Controller.Operations.enums;

import lombok.Getter;

@Getter
public enum ICMPType {
    ECHO_REPLY("0"),
    NETWORK_UNREACHABLE("3");

    private final String strOfType;

    ICMPType(String strOfType) {
        this.strOfType = strOfType;
    }
}
