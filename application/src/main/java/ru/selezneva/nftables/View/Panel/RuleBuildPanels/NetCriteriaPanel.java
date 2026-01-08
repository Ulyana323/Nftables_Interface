package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import static ru.selezneva.nftables.View.utill.PanelUtill.initCheckBoxlistener;

public class NetCriteriaPanel extends BasePanel {
    private String[] dop = {"TTL/HopLimit", "DSCP/TOS", "Длина пакета", "Фрагменты"};
    private String[] logic = {"И", "ИЛИ", "НЕТ"};
    private String[] protocols = {"tcp", "udp", "icmp", "любой"};
    JComboBox<String> protocolCheck = new JComboBox<>(protocols);
    JTextField sIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JTextField dIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JTextField sP = new JFormattedTextField(new MaskFormatter("####"));
    JTextField dP = new JFormattedTextField(new MaskFormatter("#####"));
    JTextField TTL = new JFormattedTextField(new MaskFormatter("#####"));
    JComboBox<String> DSCP = new JComboBox<>();
    JComboBox<String> fragments = new JComboBox<>();
    JTextField packageLength = new JFormattedTextField(new MaskFormatter("#####-####"));
    JCheckBox sourceIP = new JCheckBox("IP отправителя:");

    JCheckBox destIPCheckbox = new JCheckBox("IP получателя:");
    JCheckBox protocolCheckbox = new JCheckBox("Протокол:");
    JCheckBox sourcePortCheckbox = new JCheckBox("Порт отправителя:");
    JCheckBox destPortCheckbox = new JCheckBox("Порт получателя:");
    JCheckBox TTLCheckbox = new JCheckBox("TTL/HopLimit");
    JCheckBox DSCPCheckbox = new JCheckBox("DSCP/TOS");
    JCheckBox packageLengthCheckbox = new JCheckBox("Длина пакета");
    JCheckBox fragmentsCheckbox = new JCheckBox("Фрагменты");


    JPanel logicPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
    List<JRadioButton> logicOfRules = new LinkedList<>();

    {
        for (String l : logic) {
            logicOfRules.add(new JRadioButton(l));
        }
    }

    ButtonGroup bg = new ButtonGroup();
    ButtonGroup bgOfLogicRules = new ButtonGroup();


    public NetCriteriaPanel() throws ParseException {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;

        // Протокол
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridwidth = 1;
        add(protocolCheckbox, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        protocolCheck.setPreferredSize(new Dimension(150, 25));
        add(protocolCheck, gbc);
        initCheckBoxlistener(protocolCheckbox, Collections.singletonList(protocolCheck));

        // IP отправителя
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(sourceIP, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        sIP.setColumns(15);
        add(sIP, gbc);
        initCheckBoxlistener(sourceIP, Collections.singletonList(sIP));

        // IP получателя
        gbc.gridx = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(destIPCheckbox, gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        dIP.setColumns(15);
        add(dIP, gbc);
        initCheckBoxlistener(destIPCheckbox, Collections.singletonList(dIP));

        // Порт отправителя
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(sourcePortCheckbox, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        sP.setColumns(6);
        add(sP, gbc);
        initCheckBoxlistener(sourcePortCheckbox, Collections.singletonList(sP));

        // Порт получателя
        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(destPortCheckbox, gbc);

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        dP.setColumns(6);
        add(dP, gbc);
        initCheckBoxlistener(destPortCheckbox, Collections.singletonList(dP));

        // Дополнительно заголовок
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Дополнительно:"), gbc);

        // Дополнительные поля
        gbc.gridx = 1;
        gbc.gridy += 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(TTLCheckbox, gbc);
        gbc.gridx = 2;
        add(TTL, gbc);
        initCheckBoxlistener(TTLCheckbox, Collections.singletonList(TTL));

        gbc.gridx = 1;
        gbc.gridy += 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(DSCPCheckbox, gbc);
        gbc.gridx = 2;
        add(DSCP, gbc);
        initCheckBoxlistener(DSCPCheckbox, Collections.singletonList(DSCP));

        gbc.gridx = 1;
        gbc.gridy += 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(packageLengthCheckbox, gbc);
        gbc.gridx = 2;
        add(packageLength, gbc);
        initCheckBoxlistener(packageLengthCheckbox, Collections.singletonList(packageLength));

        gbc.gridx = 1;
        gbc.gridy += 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(fragmentsCheckbox, gbc);
        gbc.gridx = 2;
        add(fragments, gbc);
        initCheckBoxlistener(fragmentsCheckbox, Collections.singletonList(fragments));

        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.gridwidth = 4;

        add(new JSeparator(), gbc);

        // Логика условий
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;

        add(new JLabel("Логика условий: "), gbc);

        // Радиокнопки логики
        gbc.fill = GridBagConstraints.NONE;
        for (
                JRadioButton j : logicOfRules) {
            gbc.gridx += 1;
            add(j, gbc);
            bgOfLogicRules.add(j);
        }

        setBorder(BorderFactory.createTitledBorder("Сетевой уровень IPV4/IPV6"));
    }

}
