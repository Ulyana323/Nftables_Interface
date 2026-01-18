package ru.selezneva.nftables.View;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public abstract class KeyListen implements KeyListener {
    @Override
    public void keyTyped(KeyEvent e) {
        key(e);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        key(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        key(e);
    }

     protected abstract void key(KeyEvent e);


}
