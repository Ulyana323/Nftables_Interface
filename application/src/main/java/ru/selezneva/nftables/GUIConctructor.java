package ru.selezneva.nftables;

import ru.selezneva.nftables.View.MainFrame;

public class GUIConctructor implements Runnable{
    @Override
    public void run() {
        new MainFrame();
    }
}

