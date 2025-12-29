package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;

public class ChannelCriteriaPanel extends BasePanel {
    JTextField sMAc = new JFormattedTextField(new MaskFormatter("##:##:##:##:##:##"));
    JTextField dMac = new JFormattedTextField(new MaskFormatter("##:##:##:##:##:##"));
    JComboBox<String> opCombo = new JComboBox<>();
    JComboBox<String> ipCombo = new JComboBox<>();


    public ChannelCriteriaPanel() throws ParseException {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 3, 5, 3);
        gbc.weightx = 0.1;

        // MAC адрес источника
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("MAC адрес источника:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        sMAc.setColumns(20);
        add(sMAc, gbc);

        // MAC адрес назначения
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("MAC адрес назначения:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        dMac.setColumns(20);
        add(dMac, gbc);


        // Заголовок ARP
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Для ARP:"), gbc);


        // Операция ARP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("Операция"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        opCombo.setPreferredSize(new Dimension(150, 25));
        add(opCombo, gbc);

        // IP отправителя ARP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("IP отправителя"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        ipCombo.setPreferredSize(new Dimension(150, 25));
        add(ipCombo, gbc);

        setBorder(BorderFactory.createTitledBorder("Канальный уровень"));
    }

}
