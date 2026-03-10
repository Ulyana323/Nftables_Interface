package ru.selezneva.iptables.Controller.Operations.enums;

/**
 * Флаги специальных параметров для команды создания правила.
 */
public enum ParametersSpecial {
    LIMIT(" -m --limit "),
    LIMIT_BURST(" -m --limit-burst "),
    MAC_SOURCE(" -m mac --mac-source "),
    STATE(" -m state --state "),
    TOS(" -m tos --tos "),
    TTL(" -m ttl --ttl ");

    private final String criterion;

    ParametersSpecial(final String command) {
        this.criterion = command;
    }
    /**
     * Получить значение.
     * @return  флаг параметра для команды
     */
    public String getCriterion() {
        return criterion;
    }
}
