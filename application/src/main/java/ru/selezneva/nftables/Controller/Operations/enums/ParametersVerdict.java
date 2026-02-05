package ru.selezneva.nftables.Controller.Operations.enums;

public enum ParametersVerdict {
    ACCEPT(" -j ACCEPT"),
    TARGET(" "),
    JUMP_TO_CHAIN(" -j "),
    DROP(" -j DROP"),
    LOG(" -j  LOG"),
    LOG_LEVEL(" --log-level "),
    LOG_PREFIX(" --log-prefix "),
    REJECT(" -j REGECT"),
    NO(" NO");

    public String getCriterion() {
        return command;
    }

    private final String command;

    ParametersVerdict(String command) {
        this.command = command;
    }
}
