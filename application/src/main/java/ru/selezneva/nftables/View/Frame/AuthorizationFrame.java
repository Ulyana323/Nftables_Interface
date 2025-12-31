package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.View.Panel.AuthPanel.AuthorizationPanel;

import java.awt.*;

public class AuthorizationFrame extends BaseFrame {
    public AuthorizationFrame() {
        super("Авторизация как root");

        getContentPane().add(new AuthorizationPanel());

        setSize(new Dimension(1200, 1000));
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 400);

    }
}
