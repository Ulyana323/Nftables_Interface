package ru.selezneva.iptables.View.Panel;

import ru.selezneva.iptables.View.Switch;

import javax.swing.*;
import java.awt.*;

public final class PanelSwitcher extends JPanel implements Switch {
    private final CardLayout cardLayout = new CardLayout();

    @Override
    public void switchIt(String name) {
        cardLayout.show(this,name);
    }

    private PanelSwitcher()
    {
        setLayout(cardLayout);
    }

    @Override
    public void addWhatToSwitch(Component jPanel, String name) {
        add(jPanel,name);
    }
    private static class Holder {
        static final PanelSwitcher I = new PanelSwitcher();
    }

    public static PanelSwitcher get() { return Holder.I; }
}
