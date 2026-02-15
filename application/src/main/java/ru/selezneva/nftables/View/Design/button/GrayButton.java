package ru.selezneva.nftables.View.Design.button;

import ru.selezneva.nftables.View.Design.DesignedComponent;

import javax.swing.*;
import java.awt.*;

public class GrayButton extends JButton implements DesignedComponent {
    public GrayButton(String name) {
        super(name);
        setPreferredSize(new Dimension((int) (super.getPreferredSize().width + (super.getPreferredSize().width * 0.4)), 30));
        setForeground(new Color(105, 105, 105));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(105, 105, 105), 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        setFocusPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                setBackground(new Color(105, 105, 105));
                setForeground(Color.WHITE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                setBackground(Color.WHITE);
                setForeground(new Color(105, 105, 105));
            }
        });
    }

    @Override
    public JComponent build() {
        return this;
    }
}
