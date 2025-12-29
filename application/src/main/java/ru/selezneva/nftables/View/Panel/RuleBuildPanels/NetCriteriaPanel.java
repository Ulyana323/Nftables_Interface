package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;

public class NetCriteriaPanel extends BasePanel {
    private String[] dop = {"TTL/HopLimit", "DSCP/TOS", "Длина пакета", "Фрагменты"};
    private String[] logic = {"И", "ИЛИ", "НЕТ"};
    private String[] protocols = {"tcp", "udp", "icmp", "любой"};
    JComboBox<String> protocolCheck = new JComboBox<>(protocols);
    JTextField sIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JTextField dIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JTextField dP = new JFormattedTextField(new MaskFormatter("#####"));
    JPanel logicPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
    ButtonGroup bg = new ButtonGroup();


    public NetCriteriaPanel() throws ParseException {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;

        int row = 0;

        // Протокол
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridwidth = 1;
        add(new JLabel("Протокол:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        protocolCheck.setPreferredSize(new Dimension(150, 25));
        add(protocolCheck, gbc);

        row++;

        // IP отправителя
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("IP отправителя:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        sIP.setColumns(15);
        add(sIP, gbc);

        row++;

        // IP получателя
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("IP получателя:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        dIP.setColumns(15);
        add(dIP, gbc);

        row++;

        // Порт отправителя
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("Порт отправителя:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        JTextField sP = new JFormattedTextField(new MaskFormatter("####"));
        sP.setColumns(6);
        add(sP, gbc);

        // Порт получателя
        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("Порт получателя:"), gbc);

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        dP.setColumns(6);
        add(dP, gbc);

        row++;

        // Дополнительно заголовок
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Дополнительно"), gbc);

        row++;

        // Дополнительные поля
        for (int i = 0; i < dop.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = row + i;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.EAST;
            add(new JLabel(dop[i]), gbc);

            if (i % 2 == 0) {
                gbc.gridx = 1;
                gbc.anchor = GridBagConstraints.WEST;
                add(new JFormattedTextField(), gbc);
            } else {
                gbc.gridx = 2;
                gbc.anchor = GridBagConstraints.EAST;
                add(new JLabel(""), gbc);

                gbc.gridx = 3;
                gbc.anchor = GridBagConstraints.WEST;
                add(new JComboBox<>(), gbc);
            }
        }

        row += dop.length;

        // Логика условий
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Логика условий"), gbc);

        row++;

        // Радиокнопки логики
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;


        for (String logicItem : logic) {
            JRadioButton jRadioButton = new JRadioButton(logicItem);
            logicPanel.add(jRadioButton);
            bg.add(jRadioButton);
        }
        add(logicPanel, gbc);

        setBorder(BorderFactory.createTitledBorder("Сетевой уровень IPV4/IPV6"));
    }
}
