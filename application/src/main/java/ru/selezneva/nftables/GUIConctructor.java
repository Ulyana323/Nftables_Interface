package ru.selezneva.nftables;

import ru.selezneva.nftables.View.MainFrame;

import java.text.ParseException;

public class GUIConctructor implements Runnable{
    @Override
    public void run() {
        try {
            new MainFrame();
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}

