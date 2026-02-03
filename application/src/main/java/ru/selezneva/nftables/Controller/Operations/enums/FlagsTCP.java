package ru.selezneva.nftables.Controller.Operations.enums;

import lombok.Getter;
import lombok.Synchronized;

@Getter
public enum  FlagsTCP {
    SYN("SYN"),
    FIN("FIN"),
    RST("RST"),
    URG("URG"),
    PSH("PSH"),
    NONE("NONE"),
    ALL("ALL"),
    ALL_NONE("ALL NONE");


    private final String name;

    FlagsTCP(String name) {
        this.name = name;
    }
}
