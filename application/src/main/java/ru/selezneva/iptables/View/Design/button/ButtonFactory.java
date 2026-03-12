package ru.selezneva.iptables.View.Design.button;

import javax.swing.JButton;

/**
 * Фабрика кнопок.
 */
public final class ButtonFactory {

    private ButtonFactory() {

    }

    /**
     * Создать зеленую кнопку.
     * @param name надпись на кнопке
     * @return JButton
     */
    public static JButton createEnterButton(final String name) {
        return new GreenButton(name);
    }

    /**
     * Создать красную кнопку.
     * @param name надпись на кнопке
     * @return JButton
     */
    public static JButton createExitButton(final String name) {
        return new RedButton(name);
    }
    /**
     * Создать серую кнопку.
     * @param name надпись на кнопке
     * @return JButton
     */
    public static JButton createDefaultButton(final String name) {
        return new GrayButton(name);
    }
}
