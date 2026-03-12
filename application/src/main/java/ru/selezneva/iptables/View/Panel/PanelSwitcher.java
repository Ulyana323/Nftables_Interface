package ru.selezneva.iptables.View.Panel;

import java.awt.CardLayout;
import java.awt.Component;

import javax.swing.JPanel;

import ru.selezneva.iptables.View.Switch;

/**
 * Переключающий панели.
 */
public final class PanelSwitcher extends JPanel implements Switch {
    private final CardLayout cardLayout = new CardLayout();

    private PanelSwitcher() {
        setLayout(cardLayout);
    }

    /**
     * Переключить панель.
     * @param name ключ
     */
    @Override
    public void switchIt(final String name) {
        cardLayout.show(this, name);
    }

    /**
     * Добавить что переключать.
     * @param jPanel компонент
     * @param name ключ
     */
    @Override
    public void addWhatToSwitch(final Component jPanel, final String name) {
        add(jPanel, name);
    }
    private static class Holder {
        static final PanelSwitcher I = new PanelSwitcher();

    }

    /**
     * Получить экземпляр.
     * @return PanelSwitcher
     */
    public static PanelSwitcher get() {
        return Holder.I; }
}

