package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.View.Switch;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class Switcher implements Switch {
    Map<String, Component> frames = new HashMap<>();

    public static Switcher get() {
        return Switcher.Holder.I;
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
        static final Switcher I = new Switcher();
    }
}
