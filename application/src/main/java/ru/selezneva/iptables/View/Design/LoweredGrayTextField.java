package ru.selezneva.iptables.View.Design;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JFormattedTextField;

/**
 * Кастомное текстовое поле
 */
public class LoweredGrayTextField extends JFormattedTextField {
    /**
     * Поле без текста
     */
    public LoweredGrayTextField() {
        super();
        this.setBackground(Color.LIGHT_GRAY);
        this.setBorder(BorderFactory.createLoweredBevelBorder());
    }

    /**
     * Поле с текстом
     *
     * @param text текст
     */
    public LoweredGrayTextField(final String text) {
        super(text);
        this.setBackground(Color.LIGHT_GRAY);
        this.setBorder(BorderFactory.createLoweredBevelBorder());
    }
}
