package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.List;

public class StateCriteriaPanel extends BasePanel {
    JPanel statePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
    JPanel directionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
    ButtonGroup bg = new ButtonGroup();
    JRadioButton s = new JRadioButton("Исходное");
    JRadioButton d = new JRadioButton("Ответное");
    List<JCheckBox> stateCheck = new LinkedList<>();
    List<JCheckBox> directionCheck = new LinkedList<>();
    private String[] states = {"established", "new"};

    JCheckBox state = new JCheckBox("Состояние:");

    public StateCriteriaPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.ipady=0;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;

        // Состояние
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        add(state, gbc);

        // Чекбоксы состояний
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.gridwidth = 1;
        gbc.gridx += 1;
        gbc.anchor = GridBagConstraints.WEST;
        for (int i = 0; i < states.length; i++) {
            gbc.gridy += 1;
            stateCheck.add(new JCheckBox(states[i]));
            add(stateCheck.get(i), gbc);
        }

        gbc.gridy += 1;
        gbc.gridwidth = 4;
        gbc.gridx = 0;
        add(new JSeparator(), gbc);


        // Направление
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("Направление:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;

        bg.add(s);
        bg.add(d);
        directionPanel.add(s);
        directionPanel.add(d);
        add(directionPanel, gbc);

        setBorder(BorderFactory.createTitledBorder("Состояние (contrack)"));
    }
}
