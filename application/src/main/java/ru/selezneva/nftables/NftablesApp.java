package ru.selezneva.nftables;

import javax.swing.*;
import java.awt.*;
import java.util.Enumeration;

public final class NftablesApp {
    public static void main(String[] args) {
        GUIConctructor guiConctructor = new GUIConctructor();
        SwingUtilities.invokeLater(guiConctructor);
        // Получить все доступные шрифты
        String[] fontNames = GraphicsEnvironment
                .getLocalGraphicsEnvironment()
                .getAvailableFontFamilyNames();

       // Вывести список
        for (String fontName : fontNames) {
            System.out.println(fontName);
        }
        UIDefaults defaults = UIManager.getDefaults();
        Enumeration<Object> keys = defaults.keys();

        while (keys.hasMoreElements()) {
            Object key = keys.nextElement();
            Object value = defaults.get(key);
            if (key.toString().contains("font")) {
                System.out.println(key + " = " + value);
            }
        }
    }
}