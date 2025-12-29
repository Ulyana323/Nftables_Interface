package ru.selezneva.nftables;

import javax.swing.*;

public final class NftablesApp {
    public static void main(String[] args) {
        GUIConctructor guiConctructor=new GUIConctructor();
        SwingUtilities.invokeLater(guiConctructor);
    }
}