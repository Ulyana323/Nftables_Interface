package ru.selezneva.iptables.Controller.Operations.enums;

/**
 * Флаги и значения для вердиктов для операции создания правила.
 */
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

    private final String command;

    ParametersVerdict(final String command) {
        this.command = command;
    }

    /**
     * Получить значение.
     * @return  флаг и значение параметра для команды
     */
    public String getCriterion() {
        return command;
    }
}
