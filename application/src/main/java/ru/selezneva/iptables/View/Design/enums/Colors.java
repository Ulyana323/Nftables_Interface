package ru.selezneva.iptables.View.Design.enums;

import java.awt.Color;

/**
 * Перечисение цветов
 */
public enum Colors {
    ACCEPT_BUTTON_NOT_PRESSED(new Color(0, 100, 0)),
    ACCEPT_BUTTON_PRESSED(new Color(0, 128, 0)),
    EXTI_BUTTON_NOT_PRESSED(new Color(178, 34, 34)),
    EXTI_BUTTON_PRESSED(new Color(139, 0, 0)),

    FIELD_FOR_INPUT(new Color(211, 211, 211)),
    LIGHTER_FIELD(Color.LIGHT_GRAY),
    DIALOG_BACKGROUND(new Color(192, 192, 192));

    private Color color;

    Colors(final Color color) {
        this.color = color;
    }

    /**
     * Получть значение
     * @return цвет
     */
    public Color getColor() {
        return color;
    }
}
