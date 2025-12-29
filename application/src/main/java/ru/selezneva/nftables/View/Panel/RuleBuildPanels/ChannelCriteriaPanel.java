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
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;
        int row = 0;

        // MAC адрес источника
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("MAC адрес источника:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        sMAc.setColumns(20);
        add(sMAc, gbc);
        row++;

        // MAC адрес назначения
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("MAC адрес назначения:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        dMac.setColumns(20);
        add(dMac, gbc);
        row++;

        // Заголовок ARP
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Для ARP:"), gbc);
        row++;

        // Операция ARP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("Операция"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        opCombo.setPreferredSize(new Dimension(150, 25));
        add(opCombo, gbc);
        row++;

        // IP отправителя ARP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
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
