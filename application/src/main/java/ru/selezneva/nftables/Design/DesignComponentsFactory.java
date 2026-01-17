package ru.selezneva.nftables.Design;

import javax.swing.*;

public class DesignComponentsFactory {
    public static JButton createDesignedButton(String name) {
        switch (name) {
            case "войти": {
                return ButtonFactory.createEnterButton();
            }
        }
        return null;
    }

    // public abstract JComponent createDesignedComponent(DesignedComponent);
}
