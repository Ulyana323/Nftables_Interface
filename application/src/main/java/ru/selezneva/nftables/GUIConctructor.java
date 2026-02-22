package ru.selezneva.nftables;

import ru.selezneva.nftables.View.Design.CommonGUIDesign;
import ru.selezneva.nftables.View.Frame.MainFrame;

import javax.swing.*;
import java.awt.*;

public class GUIConctructor implements Runnable {
    @Override
    public void run() {
        try {
            Font defaultFont = new Font(Font.MONOSPACED, Font.BOLD, 15);
            ImageIcon imageIcon=new ImageIcon("D:\\JAVA\\nftables_interface\\application\\src\\main\\resources\\icon.png");
            CommonGUIDesign.setCommonFont(defaultFont);
           // CommonGUIDesign.setOptionPaneIcon(imageIcon);

            MainFrame.start();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}

