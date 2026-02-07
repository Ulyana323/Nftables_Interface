package ru.selezneva.nftables;

import ru.selezneva.nftables.View.CommonGUIDesign;
import ru.selezneva.nftables.View.Frame.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.util.Enumeration;

public class GUIConctructor implements Runnable {
    @Override
    public void run() {
        try {
            Font defaultFont = new Font(Font.MONOSPACED, Font.PLAIN, 15);
            ImageIcon imageIcon=new ImageIcon("D:\\JAVA\\nftables_interface\\application\\src\\main\\resources\\icon.png");
            CommonGUIDesign.setCommonFont(defaultFont);
           // CommonGUIDesign.setOptionPaneIcon(imageIcon);
            MainFrame.start();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}

