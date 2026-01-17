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
    public static void setExitButtonLoginInColor(JButton exitButton){
        exitButton.setForeground(Colors.EXTI_BUTTON_NOT_PRESSED.getColor());
        exitButton.setBackground(Color.WHITE);
        exitButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Colors.EXTI_BUTTON_NOT_PRESSED.getColor(), 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        exitButton.setFocusPainted(false);
        exitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        exitButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exitButton.setBackground(Colors.EXTI_BUTTON_PRESSED.getColor());
                exitButton.setForeground(Color.WHITE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                exitButton.setBackground(Color.WHITE);
                exitButton.setForeground(Colors.EXTI_BUTTON_NOT_PRESSED.getColor());
            }
        });
    }
    public static void setButtonLoginInColor(JButton button){
        button.setForeground(new Color(105, 105, 105));
        button.setBackground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(105, 105, 105), 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(105, 105, 105));
                button.setForeground(Color.WHITE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(Color.WHITE);
                button.setForeground(new Color(105, 105, 105));
            }
        });
    }

    public static void setEnterButtonLoginInColor(JButton enterButton){
        enterButton.setForeground(Colors.ACCEPT_BUTTON_NOT_PRESSED.getColor());
        enterButton.setBackground(Color.WHITE);
        enterButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Colors.ACCEPT_BUTTON_NOT_PRESSED.getColor(), 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        enterButton.setFocusPainted(false);
        enterButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        enterButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                enterButton.setBackground(Colors.ACCEPT_BUTTON_PRESSED.getColor());
                enterButton.setForeground(Color.WHITE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                enterButton.setBackground(Color.WHITE);
                enterButton.setForeground(Colors.EXTI_BUTTON_NOT_PRESSED.getColor());
            }
        });
    }
}
