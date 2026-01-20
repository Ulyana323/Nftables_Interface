package ru.selezneva.nftables.View.utill;

import ru.selezneva.nftables.Enums.Colors;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PanelUtill {
    public static void initCheckBoxlistener(JCheckBox parent, List<? extends JComponent> childs) {
        for (JComponent j : childs) {
            j.setEnabled(parent.isSelected());
        }
        parent.addItemListener(e -> {
            for (JComponent j : childs) {
                j.setEnabled(parent.isSelected());
            }
        });
    }

    public static void initRadioButtonlistener(JRadioButton parent, List<? extends JComponent> childs) {
        for (JComponent j : childs) {
            j.setEnabled(parent.isSelected());
        }
        parent.addItemListener(e -> {
            for (JComponent j : childs) {
                j.setEnabled(parent.isSelected());
            }
        });
    }

}
