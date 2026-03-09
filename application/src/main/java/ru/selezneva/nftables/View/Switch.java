package ru.selezneva.nftables.View;

import java.awt.Component;

/**
 * Умеющий переключать.
 */
public interface Switch {
    /**
     * Переключить компонент по ключу.
     * @param name ключ
     */
    void switchIt(String name);

    /**
     * Добавить компонент для возможности его смены.
     * @param component компонент
     * @param name ключ
     */
    void addWhatToSwitch(Component component, String name);
}
