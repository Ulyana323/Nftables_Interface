package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.View.Panel.AuthPanel.AuthorizationPanel;

import javax.swing.*;
import java.awt.*;

public class AuthorizationDialog extends BaseDialog {
    public AuthorizationDialog(JFrame owner) {
        super("Авторизация как root",owner);
        getContentPane().add(new AuthorizationPanel());

        setSize(new Dimension(1200, 1000));
        setDefaultLookAndFeelDecorated(true);
        setSize(400, 400);

    }
}
