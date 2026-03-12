package ru.selezneva.iptables;

import javax.swing.SwingUtilities;

/**
 * Главный класс.
 */
public final class NetFilterApp {
    private NetFilterApp() {

    }

    /**
     * Точка входа.
     * @param args args
     */
    public static void main(final String[] args) {
        GUIConctructor guiConctructor = new GUIConctructor();
        SwingUtilities.invokeLater(guiConctructor);
   }
}
