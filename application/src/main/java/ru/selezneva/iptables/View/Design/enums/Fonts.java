package ru.selezneva.iptables.View.Design.enums;

import java.awt.Font;

/**
 * Шрифты
 */
public enum Fonts {
    H1_LABEL("Bahnschrift", Font.BOLD, 20);

    private String name;
    private int style;
    private int size;

    Fonts(final String name, final int style, final int size) {
        this.name = name;
        this.style = style;
        this.size = size;
    }

    /**
     * Получить шрифт
     *
     * @return шрифт
     */
    public Font getFont() {
        return new Font(this.name, this.style, size);
    }
}
