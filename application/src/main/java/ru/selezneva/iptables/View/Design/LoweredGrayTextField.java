package ru.selezneva.iptables.View.Design;

import javax.swing.*;
import java.awt.*;

public class LoweredGrayTextField extends JFormattedTextField {
    public LoweredGrayTextField() {
        super();
        this.setBackground(Color.LIGHT_GRAY);
        this.setBorder(BorderFactory.createLoweredBevelBorder());
    }

    public LoweredGrayTextField(String text) {
        super(text);
        this.setBackground(Color.LIGHT_GRAY);
        this.setBorder(BorderFactory.createLoweredBevelBorder());
    }
}
