package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import java.awt.*;

public class StateCriteriaPanel extends BasePanel {
    JPanel statePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
    JPanel directionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
    ButtonGroup bg = new ButtonGroup();
    JRadioButton s = new JRadioButton("Исходное");
    JRadioButton d = new JRadioButton("Ответное");
    private String[] states = {"established", "new"};

    JCheckBox state = new JCheckBox("Состояние:");

    public StateCriteriaPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;

        int row = 0;

        // Состояние
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        add(state, gbc);
        row++;

        // Чекбоксы состояний
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.WEST;

        statePanel.add(new JCheckBox("Новое (new)"));
        statePanel.add(new JCheckBox("Установленное (established)"));
        statePanel.add(new JCheckBox("Связанное (related)"));
        statePanel.add(new JCheckBox("Некорректное (invalid)"));
        add(statePanel, gbc);
        row++;

        // Направление
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("Направление:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;

        bg.add(s);
        bg.add(d);
        directionPanel.add(s);
        directionPanel.add(d);
        add(directionPanel, gbc);

        setBorder(BorderFactory.createTitledBorder("Состояние (contrack)"));
    }
}
