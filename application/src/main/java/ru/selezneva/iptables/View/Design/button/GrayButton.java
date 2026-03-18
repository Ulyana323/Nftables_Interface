package ru.selezneva.iptables.View.Design.button;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;

import ru.selezneva.iptables.View.Design.DesignedComponent;

/**
 * Серая кнопка.
 */
public class GrayButton extends JButton implements DesignedComponent {
    /**
     * Конструктор.
     * @param name надпись на кнопке
     */
    public GrayButton(final String name) {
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
            public void mouseEntered(final java.awt.event.MouseEvent evt) {
                setBackground(new Color(105, 105, 105));
                setForeground(Color.WHITE);
            }

            public void mouseExited(final java.awt.event.MouseEvent evt) {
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
