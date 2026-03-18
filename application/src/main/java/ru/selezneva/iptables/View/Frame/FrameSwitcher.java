package ru.selezneva.iptables.View.Frame;

import ru.selezneva.iptables.View.Switch;

import java.awt.Component;

import java.util.HashMap;
import java.util.Map;

public class FrameSwitcher implements Switch {
    Map<String, Component> frames = new HashMap<>();

    public static FrameSwitcher get() {
        return FrameSwitcher.Holder.I;
    }

    @Override
    public void switchIt(String name) {
        for (Component frame : frames.values()) {
            frame.setVisible(false);
        }
        frames.get(name).setVisible(true);
    }

    @Override
    public void addWhatToSwitch(Component component, String name) {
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
