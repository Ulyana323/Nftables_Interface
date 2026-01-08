package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class TableCriteriaPanel extends BasePanel {
    private String[] families = {"ipv4", "ipv6", "arp", "inet", "bridge", "netdev"};
    private String[] tables = {"table1", "table2", "table3"};
    private String[] chains = {"chain1:base", "chain2:base", "chain3:regular"};
    private final JSpinner priority = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
    private final JComboBox<String> hook = new JComboBox<>();
    java.util.List<JRadioButton> choseFamily = new LinkedList<>();
    ButtonGroup familiesButtonsGroup = new ButtonGroup();
    JComboBox<String> chain = new JComboBox<>(chains);
    JComboBox<String> table = new JComboBox<>(tables);
    JComboBox<String> family = new JComboBox<>(families);

    {
        for (String f : families) {
            JRadioButton famButton = new JRadioButton(f);
            choseFamily.add(famButton);
            familiesButtonsGroup.add(famButton);
        }
    }

    public TableCriteriaPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(2, 5, 2, 5);
        gbc.weightx = 0.5;

        // Протокол
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("Семейство протоколов:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        family.setPreferredSize(new Dimension(120, 25));
        for (JRadioButton jRadioButton : choseFamily) {
            gbc.gridy += 1;
            add(jRadioButton, gbc);
        }
        add(family, gbc);

        // Таблица
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("Таблица:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        table.setPreferredSize(new Dimension(120, 25));
        add(table, gbc);

        // Цепочка
        gbc.gridy += 1;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("Цепочка:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        chain.setPreferredSize(new Dimension(150, 25));
        add(chain, gbc);

//        gbc.gridy += 1;
//        gbc.gridx = 0;
//        gbc.anchor = GridBagConstraints.EAST;
//        add(new JLabel("Хук:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.anchor = GridBagConstraints.WEST;
//        hook.setPreferredSize(new Dimension(150, 25));
//        add(hook, gbc);
//
//        // Приоритет
//        gbc.gridy += 1;
//        gbc.gridx = 0;
//        gbc.anchor = GridBagConstraints.EAST;
//        add(new JLabel("Приоритет:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.anchor = GridBagConstraints.WEST;
//        priority.setPreferredSize(new Dimension(80, 25));
//        add(priority, gbc);

        System.out.println(gbc.gridx + " " + gbc.gridy);
    }

}
