package ru.selezneva.nftables.Controller.Operations.enums;

/**
 * Перечисление утилит.
 */
public enum Family {
    IPTABLES("iptables"),
    IP6TABLES("ip6tables"),
    ARPTABLES("arptables"),
    EBTABLES("ebtables");

    private final String name;

    Family(final String name) {
        this.name = name;
    }
    /**
     * Получить значение.
     * @return  команда утилиты
     */
    public String getName() {
        return name;
    }

}
