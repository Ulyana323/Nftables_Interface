package ru.selezneva.iptables.Controller.Operations.enums;

/**
 * Типы операции, которые может запросить пользователь.
 */
public enum OperationType {
    ADD_CHAIN,
    RENAME_CHAIN,
    DELETE_CHAIN,
    ADD_RULE,
    DELETE_RULE,
    EDIT_CHAIN,
    AUTH;
}
