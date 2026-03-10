package ru.selezneva.nftables.Controller.Operations.enums;

/**
 * Флаги параметров для общих критериев.
 */
public enum ParametersCommon {
    PROTOCOL(" -P "),
    CHAIN(" -A "),
    POLICY(" --policy "),

    TABLE(" -t "),
    SOURCE_IP(" --src "),
    DEST_IP(" --dst "),
    //Интерфейс, с которого был получен пакет
    IN_INTERFACE(" --in-interface "),
    //Задает имя выходного интерфейса
    OUT_INTERFACE(" --out-interface "),
    FRAGMENT(" --fragment "),
    GOTO_CHAIN(" -g "),
    RULE_NUM(" ");

    private final String criterion;

    ParametersCommon(final String command) {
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
