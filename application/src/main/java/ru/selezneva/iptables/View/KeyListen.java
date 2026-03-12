package ru.selezneva.iptables.View;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Адаптер для события нажатия клавиши.
 */
public abstract class KeyListen implements KeyListener {
    @Override
    public void keyTyped(final KeyEvent e) {
        key(e);
    }

    @Override
    public void keyPressed(final KeyEvent e) {
        key(e);
    }

    @Override
    public void keyReleased(final KeyEvent e) {
        key(e);
    }

     protected abstract void key(KeyEvent e);

}
