package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.View.Panel.AuthPanel.AuthorizationPanel;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;

public class AuthorizationFrame extends JFrame {
    public AuthorizationFrame() throws ParseException {
        super("Autorization as root");

        getContentPane().add(new AuthorizationPanel());

        setSize(new Dimension(1200, 1000));
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 400);
        setVisible(true);

    }
}
