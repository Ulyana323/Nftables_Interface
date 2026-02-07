package ru.selezneva.nftables.View.Panel;

import ru.selezneva.nftables.View.Panel.enums.PanelType;

import javax.swing.*;
import java.text.ParseException;
import java.util.LinkedList;
import java.util.List;

public abstract class PanelCreator {
    List<JPanel> panels= new LinkedList<>();
    public abstract JPanel createPanel(PanelType panelType) throws ParseException;
}
