package ru.selezneva.nftables.View;

import ru.selezneva.nftables.PanelSwitcher;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.ParseException;

public class RuleBuilderPanel extends JPanel {

    private final PanelSwitcher panelSwitcher= PanelSwitcher.get();

    private String[] families = {"ipv4", "ipv6", "arp", "inet", "bridge", "netdev"};
    private String[] tables = {"table1", "table2", "table3"};
    private String[] chains = {"chain1:base", "chain2:base", "chain3:regular"};
    private String[] protocols = {"tcp", "upd", "icmp","любой"};
    private String[] interfaces = {"eth0"};
    private String[] states = {"established", "new"};
    private String[] action = {"accept", "drop", "reject", "jump", "return"};
    private String[] dop = {"TTL/HopLimit", "DSCP/TOS", "Длина пакета", "Фрагменты"};
    private String[] level = {"info", "warn", "severe"};
    private String[] logic = {"И", "ИЛИ", "НЕТ"};

    public RuleBuilderPanel() throws ParseException {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0; // 100% ширины родителя
        gbc.weighty = 0.2; // 20% высоты родителя
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 5, 5, 5);
        add(createTablePanel(), gbc);

        gbc.gridy = 1;
        gbc.weighty = 0.4;
        add(createNetCriteriaPanel(), gbc);

        gbc.gridy = 2;
        gbc.weighty = 0.3;
        add(createActionPanel(),gbc);

        gbc.gridy = 3;
        gbc.weighty = 0.1;
        add(createButtonPanel(),gbc);



    }

    public JPanel createTablePanel() {
        JLabel protocol = new JLabel("Протокол:");
        JLabel table = new JLabel("Таблица:");
        JLabel chain = new JLabel("Цепочка:");
        JLabel priority = new JLabel("Приоритет:");
        JComboBox<String> fam = new JComboBox<>(families);
        JComboBox<String> ch = new JComboBox<>(chains);
        JComboBox<String> th = new JComboBox<>(tables);

        JSpinner jSpinner= new JSpinner(new SpinnerNumberModel(0,0,10,1));

        JPanel choice = new JPanel();
        GridLayout gridLayout = new GridLayout(1, 3, 20, 5);
        choice.setLayout(gridLayout);
        choice.setAlignmentX(Component.CENTER_ALIGNMENT);

        protocol.setHorizontalAlignment(SwingConstants.RIGHT);
        table.setHorizontalAlignment(SwingConstants.RIGHT);
        chain.setHorizontalAlignment(SwingConstants.RIGHT);

        choice.add(protocol);
        choice.add(fam);
        choice.add(table);
        choice.add(th);
        choice.add(chain);
        choice.add(ch);
        choice.add(priority);
        choice.add(jSpinner);


        return choice;
    }

    public JPanel createNetCriteriaPanel() throws ParseException {
        JPanel match = new JPanel();
        match.setLayout(new GridLayout(6, 4, 5, 5));

       JComboBox<String> protocolCheck = new JComboBox<>(protocols);
        JTextField sIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
        JTextField dIP =  new JFormattedTextField(new MaskFormatter("###.###.#.#"));
        JTextField sP = new JFormattedTextField(new MaskFormatter("####"));
        JTextField dP = new JFormattedTextField(new MaskFormatter("#####"));

        match.add(new JLabel("Протокол:"));

        match.add(protocolCheck);
        match.add(new JLabel("IP отправителя:"));
        match.add(sIP);
        match.add(new JLabel("IP получателя:"));
        match.add(dIP);
        match.add(new JLabel("Порт отправителя:"));
        match.add(sP);
        match.add(new JLabel("Порт получателя:"));
        match.add(dP);
        match.add(new JLabel("Дополнительно"));
        match.add(new JLabel(""));

        for(int i=0;i<dop.length;i++){
            match.add( new JLabel(dop[i]));
        }
        match.add(new JFormattedTextField());
        match.add(new JComboBox<>());
        match.add(new JFormattedTextField());
        match.add(new JComboBox<>());
        match.add(new JLabel("Логика условий"));
        ButtonGroup bg=new ButtonGroup();
        for(int i=0;i<logic.length;i++){
            JRadioButton jRadioButton = new JRadioButton(logic[i]);
            match.add(jRadioButton);
            bg.add(jRadioButton);
        }

        match.setBorder(BorderFactory.createTitledBorder("Сетевой уровень IPV4/IPV6"));

        return match;
    }

    public JPanel createActionPanel() {
        JPanel act = new JPanel();
        act.setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;

        JLabel jumpTo = new JLabel("Перейти к цепочке");
        constraints.gridx=0;
        constraints.gridy=1;
        act.add(jumpTo,constraints);
        JLabel logPrefx = new JLabel("Префикс лога");
        constraints.gridx=0;
        constraints.gridy=2;
        act.add(logPrefx,constraints);
        JLabel logLevel = new JLabel("Уровень логирования");
        constraints.gridx=0;
        constraints.gridy=3;
        act.add(logLevel,constraints);


        JComboBox<String> chainCheck = new JComboBox<>(chains);
        constraints.gridx=1;
        constraints.gridy=1;
        act.add(chainCheck,constraints);
        JComboBox<String> logLevelCheck = new JComboBox<>(states);
        constraints.gridx=1;
        constraints.gridy=3;
        act.add(logLevelCheck,constraints);
        JTextField prefix = new JTextField(10);
        constraints.gridx=1;
        constraints.gridy=2;
        act.add(prefix,constraints);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        ButtonGroup btg = new ButtonGroup();

        JRadioButton accept = new JRadioButton("accept");
        JRadioButton drop = new JRadioButton("drop");
        JRadioButton reject = new JRadioButton("reject");
        JRadioButton jump = new JRadioButton("jump");
        JRadioButton retur = new JRadioButton("return");

        radioPanel.add(accept);
        radioPanel.add(drop);
        radioPanel.add(reject);
        radioPanel.add(jump);
        radioPanel.add(retur);

        btg.add(accept);
        btg.add(drop);
        btg.add(reject);
        btg.add(jump);
        btg.add(retur);

        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1.0;
        act.add(radioPanel, constraints);

        act.setBorder(BorderFactory.createTitledBorder("Вердикт"));

        return act;
    }

    private JPanel  createButtonPanel()
    {
        JPanel bottom = new JPanel();
        JButton esc = new JButton("назад");
        esc.addActionListener((ActionEvent e)->{
            if(e.getSource().equals(esc)){
                panelSwitcher.switchIt("show");
            }
        });
        JButton save = new JButton("Сохранить правила");
        bottom.add(esc);
        bottom.add(save);
        return bottom;


    }


}
