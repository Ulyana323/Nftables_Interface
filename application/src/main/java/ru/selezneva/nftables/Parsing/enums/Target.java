package ru.selezneva.nftables.Parsing.enums;

public enum Target {
    ACCEPT("ACCEPT"),
    DROP("DROP"),
    LOG("LOG"),
    LOG_LEVEL("LOG --log-level"),
    LOG_PREFIX("LOG --log-prefix"),
    REJECT("REGECT");

    public String getCommand() {
        return command;
    }

    private final String command;

    Target(String command) {
        this.command = command;
    }
}
