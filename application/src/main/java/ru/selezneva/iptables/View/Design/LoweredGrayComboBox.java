package ru.selezneva.iptables.View.Design;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;

/**
 * Кастомный выпадающий список
 */
public class LoweredGrayComboBox extends JComboBox<String> {
    /**
     * Конструктор
     */
    public LoweredGrayComboBox() {
        super();
        this.setBackground(Color.LIGHT_GRAY);
        this.setBorder(BorderFactory.createLoweredBevelBorder());

    }
}
