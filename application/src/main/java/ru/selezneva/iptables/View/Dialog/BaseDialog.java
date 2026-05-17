package ru.selezneva.iptables.View.Dialog;

import java.awt.BorderLayout;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;

import ru.selezneva.iptables.View.Design.enums.Colors;

/**
 * Базовый диалог
 */
public abstract class BaseDialog extends JDialog {
    /**
     * Конструктор
     * @param title надпись на рамке
     * @param owner окно
     */
    public BaseDialog(final String title, final JFrame owner) {
        super(owner, title, true);
        initView();
        initListeners();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(owner);
    }

    private void initView() {
        setBackground(Colors.FIELD_FOR_INPUT.getColor());
        setLayout(new BorderLayout());
        getContentPane().setBackground(Colors.DIALOG_BACKGROUND.getColor());
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("linux_netfilter-logo-120x120.jpg"));
        setIconImage(imageIcon.getImage());
    }

    private void initListeners() {

    }

}
