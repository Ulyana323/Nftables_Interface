package ru.selezneva.nftables.View.utill;

import javax.swing.*;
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

    public static String getChoiceFromRadioButtons(List<JRadioButton> childs) {
        for (JRadioButton j : childs) {
            if(j.isSelected()){
                return j.getText();
            }
        }
        return "ACCEPT";
    }

    public static String getStatesFromToggleButtons(JCheckBox parent, JToggleButton... buttons) {
        StringBuilder str = new StringBuilder();
        if (parent.isSelected()) {
            for (JToggleButton button : buttons) {
                if (button.isSelected()) {
                    str.append(button.getText()).append(",");
                }
            }
            return str.substring(0, str.length() - 1);
        }
        return "не установлено";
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

    public static String getSelectedCriteriaFieldValue(JCheckBox checkBox, JTextField component) {
        if (checkBox.isSelected()) {
            return component.getText();
        }
        return "не установлен";
    }

    public static String getSelectedCriteriaRangePort(JCheckBox checkBox, JSpinner start, JSpinner end) {
        StringBuilder range = new StringBuilder();
        if (checkBox.isSelected()) {
            range.append(start.getValue().toString()).append(":").append(end.getValue().toString());
            return range.toString();
        }
        return "не установлен";
    }

    public static String getSelectedCriteriaNumberFromSpinner(JCheckBox checkBox, JSpinner port) {
        if (checkBox.isSelected()) {
            return port.getValue().toString();
        }
        return "не установлен";
    }


    public static Object getSelectedCriteriaComboBoxValue(JCheckBox checkBox, JComboBox<String> component) {
        if (checkBox.isSelected()) {
            return component.getSelectedItem();
        }
        return "не установлен";
    }

}
