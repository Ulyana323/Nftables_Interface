package ru.selezneva.nftables.Controller.Operations.enums;

public enum ParametersVerdict {
    ACCEPT(" ACCEPT"),
    TARGET(" "),
    JUMP_TO_CHAIN("-j "),
    DROP(" DROP"),
    LOG(" LOG"),
    LOG_LEVEL(" LOG --log-level "),
    LOG_PREFIX(" LOG --log-prefix "),
    REJECT(" REGECT"),
    NO(" NO");

    public String getCriterion() {
        return command;
    }

    private final String command;

    ParametersVerdict(String command) {
        this.command = command;
    }
}
