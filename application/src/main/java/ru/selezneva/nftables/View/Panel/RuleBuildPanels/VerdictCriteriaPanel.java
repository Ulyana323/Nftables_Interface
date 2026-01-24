package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import com.google.common.collect.ImmutableList;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;

public class VerdictCriteriaPanel extends BasePanel {

    JRadioButton acceptRudioButton = new JRadioButton("accept");
    JRadioButton dropRudioButton = new JRadioButton("drop");
    JRadioButton rejectRudioButton = new JRadioButton("reject");
    JRadioButton jumpRudioButton = new JRadioButton("jump");
    JRadioButton logRudioButton = new JRadioButton("log");
    JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
    ButtonGroup btg = new ButtonGroup();
    JTextField prefixField = new JTextField();
    JCheckBox logLevelCheckBox = new JCheckBox("Уровень логирования:");
    JCheckBox logPrefxCheckBox = new JCheckBox("Префикс лога:");
    JCheckBox toChainCheckBox = new JCheckBox("Перейти к цепочке:");
    private String[] states = {"established", "new"};
    JComboBox<String> logLevelCheck = new JComboBox<>(states);
    private String[] chains = {"chain1:base", "chain2:base", "chain3:regular"};
    JComboBox<String> chainCheck = new JComboBox<>(chains);

    public VerdictCriteriaPanel() {
        initView();
        initListeners();

    }

    private void initView() {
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


        radioPanel.add(acceptRudioButton);
        radioPanel.add(dropRudioButton);
        radioPanel.add(rejectRudioButton);
        radioPanel.add(logRudioButton);
        radioPanel.add(jumpRudioButton);

        btg.add(acceptRudioButton);
        btg.add(dropRudioButton);
        btg.add(rejectRudioButton);
        btg.add(logRudioButton);
        btg.add(jumpRudioButton);

        add(radioPanel, constraints);
        row++;

        // Перейти к цепочке
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(toChainCheckBox, constraints);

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
        add(logPrefxCheckBox, constraints);

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        prefixField.setColumns(20);
        add(prefixField, constraints);

        row++;

        // Уровень логирования
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(logLevelCheckBox, constraints);

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        logLevelCheck.setPreferredSize(new Dimension(150, 25));
        add(logLevelCheck, constraints);

        setBorder(BorderFactory.createTitledBorder("Вердикт"));
    }

    private void initListeners() {
        PanelUtill.initCheckBoxlistener(logLevelCheckBox, Collections.singletonList(logLevelCheck));
        PanelUtill.initCheckBoxlistener(logPrefxCheckBox, Collections.singletonList(prefixField));
        PanelUtill.initCheckBoxlistener(toChainCheckBox, Collections.singletonList(chainCheck));
        PanelUtill.initRadioButtonlistener(logRudioButton, ImmutableList.of(logLevelCheckBox,logPrefxCheckBox));
        PanelUtill.initRadioButtonlistener(jumpRudioButton, ImmutableList.of(toChainCheckBox,chainCheck));


    }

}
