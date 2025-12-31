package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.Switch;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class FrameSwitcher implements Switch {
    Map<String,JFrame> frames = new HashMap<>();
    @Override
    public void switchIt(String name) {
//        for(JFrame frame:frames.values()){
//            frame.setVisible(false);
//        }
        frames.get(name).setVisible(true);
    }

    @Override
    public void addWhatToSwitch(Component component, String name) {
        if(!frames.containsKey(name)){
            frames.put(name,(JFrame) component);
        }
    }

    private static class Holder {
        static final FrameSwitcher I = new FrameSwitcher();
    }

    public static FrameSwitcher get() { return FrameSwitcher.Holder.I; }
}
