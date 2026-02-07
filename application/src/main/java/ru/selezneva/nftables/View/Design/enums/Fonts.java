package ru.selezneva.nftables.View.Design.enums;

import java.awt.*;

public enum Fonts {
    H1_LABEL("Bahnschrift", Font.BOLD, 20);

    private String name;
    private int style;
    private int size;

    Fonts(String name, int style, int size) {
        this.name=name;
        this.style=style;
        this.size=size;
    }
    public Font getFont() {
        return new Font(this.name,this.style,size);
    }
}
