package ru.selezneva.nftables;

import ru.selezneva.nftables.View.Frame.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.util.Enumeration;

public class GUIConctructor implements Runnable {
    @Override
    public void run() {
        try {
            Font defaultFont = new Font("Bahnschrift", Font.PLAIN, 14);
            setCommonFont(defaultFont);
            new MainFrame();
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    private void setCommonFont(Font defaultFont) {
        UIDefaults defaults = UIManager.getDefaults();
        Enumeration<Object> keys = defaults.keys();

        while (keys.hasMoreElements()) {
            Object key = keys.nextElement();
            Object value = defaults.get(key);
            if (key.toString().contains("font")) {
          //      System.out.println(key + " = " + value);
                UIManager.put(key,defaultFont);
            }
        }

    }
}

