package ru.selezneva.nftables.View.Design;

import ru.selezneva.nftables.View.Design.button.ButtonFactory;
import ru.selezneva.nftables.View.Design.enums.ButtonTypes;

import javax.swing.*;

public class DesignComponentsFactory {
    public static JButton createDesignedButton(String name, ButtonTypes buttonType) {
        switch (buttonType) {
            case ENTER: {
                return ButtonFactory.createEnterButton(name);
            }
            case EXIT: {
                return ButtonFactory.createExitButton(name);
            }
            default: {
                return ButtonFactory.createDefaultButton(name);
            }
        }
    }

    // public abstract JComponent createDesignedComponent(DesignedComponent);
}
