package ru.selezneva.iptables.View.Frame;

import ru.selezneva.iptables.View.Panel.AuthPanel.AuthorizationPanel;

import java.awt.Dimension;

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
