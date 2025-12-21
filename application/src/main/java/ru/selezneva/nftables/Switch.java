package ru.selezneva.nftables;

import javax.swing.*;
import java.awt.*;

public interface Switch {
    void switchIt(String name);
    void addWhatToSwitch(JComponent jPanel,String name);
}
