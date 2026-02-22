package ru.selezneva.nftables.View.Design;

import ru.selezneva.nftables.View.Design.enums.Colors;

import javax.swing.*;
import java.awt.*;

public class DesignUtill {

    public static void setDefaultInputDesign(JComponent... components) {
        for (JComponent component : components) {
            component.setBackground(Colors.FIELD_FOR_INPUT.getColor());
            component.setBorder(BorderFactory.createLoweredBevelBorder());
        }
    }
    public static void setDefaultJMenu(JComponent... components) {
        for (JComponent component : components) {
            component.setBackground(Colors.FIELD_FOR_INPUT.getColor());
            component.setBorder(BorderFactory.createRaisedBevelBorder());
            component.setFont(new Font(Font.MONOSPACED, Font.BOLD, 15));
        }
    }

    public static void setDefaultTable(JTable table) {
        table.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(Color.GREEN);
        table.setRowHeight(20);
        table.getTableHeader().setReorderingAllowed(false);
    }
}
