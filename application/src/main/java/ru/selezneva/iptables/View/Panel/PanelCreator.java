package ru.selezneva.iptables.View.Panel;

import ru.selezneva.iptables.View.Panel.enums.PanelType;

import javax.swing.*;
import java.text.ParseException;

public abstract class PanelCreator {
    public abstract JPanel createPanel(PanelType panelType) throws ParseException;
}
