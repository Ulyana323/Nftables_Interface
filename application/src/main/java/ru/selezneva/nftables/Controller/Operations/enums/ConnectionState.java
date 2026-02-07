package ru.selezneva.nftables.Controller.Operations.enums;

public enum ConnectionState {

    ESTABLISHED("established"),
    NEW("new"),
    RELATED("related"),
    INVALID("invalid");


    private  final String name;

     ConnectionState(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
