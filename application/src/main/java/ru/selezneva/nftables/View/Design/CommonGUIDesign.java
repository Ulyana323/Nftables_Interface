package ru.selezneva.nftables.View.Design;

import javax.swing.*;
import java.awt.*;
import java.util.Enumeration;

public class CommonGUIDesign {
    //    public static void setOptionPaneIcon(ImageIcon icon) {
//
//        UIManager.put("OptionPane.informationIcon", icon);
//        UIManager.put("OptionPane.warningIcon", icon);
//        UIManager.put("OptionPane.errorIcon", icon);
//        UIManager.put("OptionPane.questionIcon", icon);
//    }
    public static void setCommonFont(Font defaultFont) {
        UIDefaults defaults = UIManager.getDefaults();
        Enumeration<Object> keys = defaults.keys();

        while (keys.hasMoreElements()) {
            Object key = keys.nextElement();
            Object value = defaults.get(key);
            if (key.toString().contains("font")) {
                //System.out.println(key + " = " + value);
                UIManager.put(key, defaultFont);
            }
              //  System.out.println(key + " = " + value);
           // UIManager.put("InternalFrame.paletteBorder", BorderFactory.createLineBorder(Color.BLACK));
        }
    }
}
