package ru.selezneva.iptables.Model;

import lombok.Getter;

/**
 * Сущность интерфейса.
 */
public class Interface implements IptableNode {
    @Getter
    private final String interfaceName;

    /**
     * Конструктор.
     * @param name имя интерфейса
     */
    public Interface(final String name) {
        this.interfaceName = name;
    }

}
