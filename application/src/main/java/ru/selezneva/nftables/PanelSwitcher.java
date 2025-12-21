package ru.selezneva.nftables;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    public void addWhatToSwitch(JComponent jPanel, String name) {
        add(jPanel,name);
    }
    private static class Holder {
        static final PanelSwitcher I = new PanelSwitcher();
    }

    public static PanelSwitcher get() { return Holder.I; }
}
