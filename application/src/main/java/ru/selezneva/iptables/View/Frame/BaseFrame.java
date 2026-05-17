package ru.selezneva.iptables.View.Frame;

import javax.swing.JFrame;
import javax.swing.ImageIcon;

/**
 * Базовое окно
 */
public abstract class BaseFrame extends JFrame {
    /**
     * Конструктор окна
     * @param title название рамки
     */
    public BaseFrame(final String title) {
        super(title);
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("linux_netfilter-logo-120x120.jpg"));
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setIconImage(imageIcon.getImage());
    }
}
