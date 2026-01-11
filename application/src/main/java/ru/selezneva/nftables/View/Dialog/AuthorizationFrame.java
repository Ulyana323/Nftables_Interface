package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.View.Frame.BaseFrame;
import ru.selezneva.nftables.View.Panel.AuthPanel.AuthorizationPanel;

import java.awt.*;

public class AuthorizationFrame extends BaseFrame {
    public AuthorizationFrame() {
        super("Авторизация");
        getContentPane().add(new AuthorizationPanel());
        setSize(new Dimension(1000, 500));
        setDefaultLookAndFeelDecorated(true);
        setSize(400, 400);
    }
}
