package ru.selezneva.iptables.View.Design;

import java.awt.Font;

import javax.swing.UIDefaults;
import javax.swing.UIManager;

import java.util.Enumeration;

/**
 * Класс для задания общих параметров внешнего вида графических элементов.
 */
public final class CommonGUIDesign {

    private CommonGUIDesign() {

    }
    //    public static void setOptionPaneIcon(ImageIcon icon) {
//
//        UIManager.put("OptionPane.informationIcon", icon);
//        UIManager.put("OptionPane.warningIcon", icon);
//        UIManager.put("OptionPane.errorIcon", icon);
//        UIManager.put("OptionPane.questionIcon", icon);
//    }

    /**
     * Установка общего шрифта для приложения.
     * @param defaultFont шрифт
     */
    public static void setCommonFont(final Font defaultFont) {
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
