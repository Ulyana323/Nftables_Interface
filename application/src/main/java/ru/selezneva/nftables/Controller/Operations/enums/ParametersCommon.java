package ru.selezneva.nftables.Controller.Operations.enums;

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

    public String getCriterion() {
        return criterion;
    }

    private final String criterion;

    ParametersCommon(String command) {
        this.criterion = command;
    }


}
