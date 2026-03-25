package ru.selezneva.iptables.View.Frame;

import ru.selezneva.iptables.View.Switch;

import java.awt.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Переключающий окна
 */
public class FrameSwitcher implements Switch {
    private final Map<String, Component> frames = new HashMap<>();

    /**
     * Получить экземпляр
     *
     * @return FrameSwitcher
     */
    public static FrameSwitcher get() {
        return FrameSwitcher.Holder.I;
    }

    /**
     * Переключить окно
     *
     * @param name ключ
     */
    @Override
    public void switchIt(final String name) {
        for (Component frame : frames.values()) {
            frame.setVisible(false);
        }
        frames.get(name).setVisible(true);
    }

    /**
     * Добавить окно для переключения
     *
     * @param component компонент
     * @param name      ключ
     */
    @Override
    public void addWhatToSwitch(final Component component, final String name) {
        if (!frames.containsKey(name)) {
            frames.put(name, component);
        } else {
            frames.remove(frames.get(name));
            frames.put(name, component);
        }
    }

    private static class Holder {
        static final FrameSwitcher I = new FrameSwitcher();
    }
}
