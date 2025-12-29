package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;
import java.util.LinkedList;
import java.util.List;

public class NetCriteriaPanel extends BasePanel {
    private String[] dop = {"TTL/HopLimit", "DSCP/TOS", "Длина пакета", "Фрагменты"};
    private String[] logic = {"И", "ИЛИ", "НЕТ"};
    private String[] protocols = {"tcp", "udp", "icmp", "любой"};
    JComboBox<String> protocolCheck = new JComboBox<>(protocols);
    JTextField sIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JTextField dIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JTextField dP = new JFormattedTextField(new MaskFormatter("#####"));
    JTextField TTL = new JFormattedTextField(new MaskFormatter("#####"));
    JComboBox<String> DSCP = new JComboBox<>();
    JComboBox<String> fragments = new JComboBox<>();
    JTextField packageLength = new JFormattedTextField(new MaskFormatter("#####-####"));


    JPanel logicPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
    List<JRadioButton> logicOfRules = new LinkedList<>();

    {
        for(String l:logic){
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
        add(new JLabel("Протокол:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        protocolCheck.setPreferredSize(new Dimension(150, 25));
        add(protocolCheck, gbc);

        // IP отправителя
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("IP отправителя:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        sIP.setColumns(15);
        add(sIP, gbc);

        // IP получателя
        gbc.gridx = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("IP получателя:"), gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        dIP.setColumns(15);
        add(dIP, gbc);


        // Порт отправителя
        gbc.gridx = 0;
        gbc.gridy = 2;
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

        // Дополнительно заголовок
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Дополнительно:"), gbc);

        // Дополнительные поля
        for (int i = 0; i < dop.length; i++) {
            gbc.gridx = 1;
            gbc.gridy += 1;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.EAST;
            add(new JCheckBox(dop[i]), gbc);

            if(i==0){
                gbc.gridx = 2;
                add(TTL,gbc);
            }else if(i==1){
                gbc.gridx = 2;
                add(DSCP,gbc);
            }else if(i==2){
                gbc.gridx = 2;
                add(packageLength,gbc);
            }else{
                gbc.gridx = 2;
                add(fragments,gbc);
            }
        }

        gbc.gridx = 0;
        gbc.gridy +=1;
        gbc.gridwidth = 4;
        add(new JSeparator(),gbc);

        // Логика условий
        gbc.gridx = 0;
        gbc.gridy +=1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Логика условий: "), gbc);

        // Радиокнопки логики
        gbc.fill=GridBagConstraints.NONE;
        for (JRadioButton j : logicOfRules) {
            gbc.gridx +=1;
            add(j,gbc);
           bgOfLogicRules.add(j);
        }
        setBorder(BorderFactory.createTitledBorder("Сетевой уровень IPV4/IPV6"));
    }
}
