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
    public static String  getSelectedCriteriaFieldValue(JCheckBox checkBox,JTextField component){
        if(checkBox.isSelected()){
            return component.getText();
        }
        return "не установлен";
    }
    public static Object getSelectedCriteriaComboBoxValue(JCheckBox checkBox,JComboBox<String> component){
        if(checkBox.isSelected()){
            return component.getSelectedItem();
        }
        return "не установлен";
    }
    //todo методы парсинга диапазонов значений
    public static String parseRangeFrom(String range){
        return "";
    }
    public static String parseRangeTo(String range){
        return "";
    }
}
