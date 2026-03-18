package ru.selezneva.iptables.View.Design;

import javax.swing.JButton;
import javax.swing.JFormattedTextField;

import ru.selezneva.iptables.View.Design.button.ButtonFactory;
import ru.selezneva.iptables.View.Design.enums.ButtonTypes;

/**
 * Фабрика кастомных графических компонентов.
 */
public final class DesignComponentsFactory {
    private DesignComponentsFactory() {

    }

    /**
     * Конструктор.
     *
     * @param name       надпись на кнопке
     * @param buttonType тип кнопки
     * @return кнопка
     */
    public static JButton createDesignedButton(final String name, final ButtonTypes buttonType) {
        switch (buttonType) {
            case ENTER: {
                return ButtonFactory.createEnterButton(name);
            }
            case EXIT: {
                return ButtonFactory.createExitButton(name);
            }
            default: {
                return ButtonFactory.createDefaultButton(name);
            }
        }
    }

    /**
     * Создать текстовое поле.
     *
     * @param text   текст
     * @param isText с текстом ли
     * @return текстовое поле
     */
    public static JFormattedTextField createDesignedTextField(final String text, final boolean isText) {
        if (isText) {
            return new LoweredGrayTextField(text);
        } else {
            return new LoweredGrayTextField();
        }
    }

}
