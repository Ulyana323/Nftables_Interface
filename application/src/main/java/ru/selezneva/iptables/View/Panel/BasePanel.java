package ru.selezneva.iptables.View.Panel;

import javax.swing.JPanel;

import ru.selezneva.iptables.View.Design.enums.Colors;

/**
 * Базовая панель
 */
public abstract class BasePanel extends JPanel {
    /**
     * Конструктор
     */
    public BasePanel() {
        initView();
    }

    private void initView() {
        setBackground(Colors.FIELD_FOR_INPUT.getColor());
    }
}
