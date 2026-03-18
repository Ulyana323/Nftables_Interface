package ru.selezneva.iptables.View.Design;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.ListSelectionModel;
import javax.swing.JComponent;
import javax.swing.JTable;

import ru.selezneva.iptables.View.Design.enums.Colors;

/**
 * Утилиты для графических компонентов
 */
public final class DesignUtill {

    private DesignUtill() {

    }

    /**
     * Установить базовый дизайн графических компонентов.
     * @param components компоненты
     */
    public static void setDefaultInputDesign(final JComponent... components) {
        for (JComponent component : components) {
            component.setBackground(Colors.FIELD_FOR_INPUT.getColor());
            component.setBorder(BorderFactory.createLoweredBevelBorder());
        }
    }

    /**
     * Установить базовый дизайн меню.
     * @param components компоненты
     */
    public static void setDefaultJMenu(final JComponent... components) {
        for (JComponent component : components) {
            component.setBackground(Colors.FIELD_FOR_INPUT.getColor());
            component.setBorder(BorderFactory.createRaisedBevelBorder());
            component.setFont(new Font(Font.MONOSPACED, Font.BOLD, 15));
        }
    }
    /**
     * Установить базовый дизайн таблицы.
     * @param table таблица
     */
    public static void setDefaultTable(final JTable table) {
        table.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(Color.GREEN);
        table.setRowHeight(20);
        table.getTableHeader().setReorderingAllowed(false);
    }
}
