package ru.selezneva.nftables.Design;

import javax.swing.*;

public class ButtonFactory {
    public static JButton createEnterButton() {
        return new EnterButton("ВОЙТИ");
    }
    public static JButton createОКButton() {
        return new EnterButton("ОК");
    }
}
