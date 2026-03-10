package ru.selezneva.nftables;

import java.awt.Font;
import javax.swing.ImageIcon;

import ru.selezneva.nftables.View.Design.CommonGUIDesign;
import ru.selezneva.nftables.View.Frame.MainFrame;

/**
 * Точка входа в программу.
 */
public class GUIConctructor implements Runnable {
    /**
     * Точка входа в программу.
     */
    @Override
    public void run() {
        try {
            Font defaultFont = new Font(Font.MONOSPACED, Font.BOLD, 15);
            ImageIcon imageIcon = new ImageIcon("D:\\JAVA\\nftables_interface\\application\\src\\main\\resources\\icon.png");
            CommonGUIDesign.setCommonFont(defaultFont);
            // CommonGUIDesign.setOptionPaneIcon(imageIcon);
            new MainFrame();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}

