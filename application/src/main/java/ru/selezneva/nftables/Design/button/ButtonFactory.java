package ru.selezneva.nftables.Design.button;

import ru.selezneva.nftables.Design.button.GrayButton;
import ru.selezneva.nftables.Design.button.GreenButton;
import ru.selezneva.nftables.Design.button.RedButton;

import javax.swing.*;

public class ButtonFactory {
    public static JButton createEnterButton(String name) {
        return new GreenButton(name.toUpperCase());
    }

    public static JButton createExitButton(String name) {
        return new RedButton(name.toUpperCase());
    }

    public static JButton createDefaultButton(String name) {
        return new GrayButton(name.toUpperCase());
    }
}
