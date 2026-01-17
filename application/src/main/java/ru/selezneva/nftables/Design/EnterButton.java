package ru.selezneva.nftables.Design;

import ru.selezneva.nftables.Enums.Colors;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import java.awt.*;

public class EnterButton extends JButton implements DesignedComponent {
    public EnterButton(String name){
        super(name);
        setForeground(Color.WHITE);
        setBackground(Colors.ACCEPT_BUTTON_NOT_PRESSED.getColor());
        setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        setFocusPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        PanelUtill.setEnterButtonLoginInColor(this);
    }

    @Override
    public JComponent build() {
        return this;
    }
}
