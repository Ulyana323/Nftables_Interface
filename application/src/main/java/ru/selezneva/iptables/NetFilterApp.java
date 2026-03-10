package ru.selezneva.iptables;

import javax.swing.*;

public final class NetFilterApp {
    public static void main(String[] args) {
        GUIConctructor guiConctructor = new GUIConctructor();
        SwingUtilities.invokeLater(guiConctructor);
   }
}