package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import java.awt.*;

public class VerdictCriteriaPanel extends BasePanel {
    private String[] states = {"established", "new"};
    private String[] chains = {"chain1:base", "chain2:base", "chain3:regular"};
    String[] verdicts = {"accept", "drop", "reject", "jump", "return"};
    JComboBox<String> logLevelCheck = new JComboBox<>(states);
    JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
    ButtonGroup btg = new ButtonGroup();
    JComboBox<String> chainCheck = new JComboBox<>(chains);
    JTextField prefix = new JTextField();
    JCheckBox logLevel = new JCheckBox("Уровень логирования:");

    public VerdictCriteriaPanel(){
       setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(5, 5, 5, 5);
        constraints.weightx = 1.0;

        int row = 0;

        // Радиокнопки вердикта
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.gridwidth = 4;
        constraints.anchor = GridBagConstraints.CENTER;

        for (String verdict : verdicts) {
            JRadioButton rb = new JRadioButton(verdict);
            radioPanel.add(rb);
            btg.add(rb);
        }
        add(radioPanel, constraints);
        row++;

        // Перейти к цепочке
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(new JLabel("Перейти к цепочке:"), constraints);

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        chainCheck.setPreferredSize(new Dimension(200, 25));
        add(chainCheck, constraints);
        row++;

        // Префикс лога
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        JCheckBox logPrefx = new JCheckBox("Префикс лога:");
        add(logPrefx, constraints);

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        prefix.setColumns(20);
        add(prefix, constraints);
        row++;

        // Уровень логирования
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(logLevel, constraints);

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        logLevelCheck.setPreferredSize(new Dimension(150, 25));
        add(logLevelCheck, constraints);

        setBorder(BorderFactory.createTitledBorder("Вердикт"));
    }

}
