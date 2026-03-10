package ru.selezneva.iptables.View.Design.button;

import javax.swing.*;

public class ButtonFactory {
    public static JButton createEnterButton(String name) {return new GreenButton(name);}


    public static JButton createExitButton(String name) {
        return new RedButton(name);
    }

    public static JButton createDefaultButton(String name) {
        return new GrayButton(name);
    }
}
