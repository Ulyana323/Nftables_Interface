package ru.selezneva.nftables.View.Design;

import javax.swing.*;
import java.awt.*;

public class LoweredGrayComboBox extends JComboBox<String> {
    public LoweredGrayComboBox() {
        super();
        this.setBackground(Color.LIGHT_GRAY);
        this.setBorder(BorderFactory.createLoweredBevelBorder());

    }
}
