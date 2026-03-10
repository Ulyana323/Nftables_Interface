package ru.selezneva.iptables.View.Design;

import ru.selezneva.iptables.View.Design.button.ButtonFactory;
import ru.selezneva.iptables.View.Design.enums.ButtonTypes;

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

    public static JFormattedTextField createDesignedTextField(String text, boolean isText) {
        if (isText) {
            return new LoweredGrayTextField(text);
        } else return new LoweredGrayTextField();
    }

    // public abstract JComponent createDesignedComponent(DesignedComponent);
}
