package ru.selezneva.nftables.Design.button;

import ru.selezneva.nftables.Design.DesignedComponent;
import ru.selezneva.nftables.Design.enums.Colors;

import javax.swing.*;
import java.awt.*;

public class RedButton extends JButton implements DesignedComponent {

    public RedButton(String name) {
        super(name);
        setForeground(Colors.EXTI_BUTTON_NOT_PRESSED.getColor());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Colors.EXTI_BUTTON_NOT_PRESSED.getColor(), 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        setFocusPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                setBackground(Colors.EXTI_BUTTON_PRESSED.getColor());
                setForeground(Color.WHITE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                setBackground(Color.WHITE);
                setForeground(Colors.EXTI_BUTTON_NOT_PRESSED.getColor());
            }
        });
    }

    @Override
    public JComponent build() {
        return this;
    }
}
