package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.View.Frame.BaseFrame;
import ru.selezneva.nftables.View.Panel.AuthPanel.AuthorizationPanel;

import java.awt.*;

public class AuthorizationFrame extends BaseFrame {
    public AuthorizationFrame() {
        super("");
        getContentPane().add(new AuthorizationPanel());
        setMinimumSize(new Dimension(400, 300));
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }
}
