package ru.selezneva.nftables.Controller.Operations.enums;

/**
 * Флаги параметров транспортного протокола для операции создания правила.
 */
public enum ParametersTransportProtocol {
    TCP_SOURCE_PORT(" --protocol tcp --sport "),
    TCP_DEST_PORT(" --protocol tcp --dport "),
    TCP_FLAGS(" --protocol tcp --tcp-flags "),
    SYN(" --protocol tcp --syn "),
    OPTION(" --protocol tcp --tcp-option "),
    ICMP_TYPE(" --protocol icmp --icmp-type "),
    UDP_SOURCE_PORT(" --protocol udp --sport "),
    UDP_DEST_PORT(" --protocol udp --dport "),
    TCP_MULTUPORT_SP(" --source-port "),
    TCP_MULTUPORT_DP(" --destination-port "),
    UDP_MULTUPORT_SP(" --source-port "),
    UDP_MULTUPORT_DP(" --destination-port ");


    private final String criterion;

    ParametersTransportProtocol(final String command) {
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
