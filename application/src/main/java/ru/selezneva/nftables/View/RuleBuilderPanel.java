package ru.selezneva.nftables.View;

import javax.swing.*;
import java.awt.*;

public class RuleBuilderPanel extends JPanel {

    private String[] families = {"ipv4", "ipv6", "arp", "inet", "bridge", "netdev"};
    private String[] tables = {"table1", "table2", "table3"};
    private String[] chains = {"chain1:base", "chain2:base", "chain3:regular"};
    private String[] protocols = {"tcp", "upd", "icmp"};
    private String[] interfaces = {"eth0"};
    private String[] states = {"established", "new"};
    private String[] action = {"accept", "drop", "reject", "jump", "return"};
    private String[] level = {"info", "warn", "severe"};

    public RuleBuilderPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0; // 100% ширины родителя
        gbc.weighty = 0.2; // 20% высоты родителя
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(createTablePanel(), gbc);

        gbc.gridy = 1;
        gbc.weighty = 0.5;
        add(createCriteriaPanel(), gbc);

        gbc.gridy = 2;
        gbc.weighty = 0.3;
        add(createActionPanel(),gbc);

    }

    public JPanel createTablePanel() {
        JLabel protocol = new JLabel("Протокол:");
        JLabel table = new JLabel("Таблица:");
        JLabel chain = new JLabel("Цепочка:");
        JComboBox<String> fam = new JComboBox<>(families);
        JComboBox<String> ch = new JComboBox<>(chains);
        JComboBox<String> th = new JComboBox<>(tables);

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


        return choice;
    }

    public JPanel createCriteriaPanel() {
        JLabel protocol = new JLabel("Протокол:");
        JLabel souceIP = new JLabel("IP отправителя:");
        JLabel soucePort = new JLabel("Порт отправителя:");
        JLabel state = new JLabel("Состояние:");
        JLabel interfac = new JLabel("Интерфейс:");
        JLabel destIP = new JLabel("IP получателя:");
        JLabel destPort = new JLabel("Порт получателя:");
        JLabel counter = new JLabel("Счетчик:");

        JComboBox<String> protocolCheck = new JComboBox<>(protocols);
        JComboBox<String> interfaceCheck = new JComboBox<>(interfaces);
        JComboBox<String> stateCheck = new JComboBox<>(states);
        JRadioButton counterEnable = new JRadioButton();
        JTextField sIP = new JTextField(14);
        JTextField dIP = new JTextField(14);
        JTextField sP = new JTextField(5);
        JTextField dP = new JTextField(5);

        JPanel match = new JPanel();
        match.setLayout(new GridLayout(4, 4, 5, 5));

        protocol.setHorizontalAlignment(SwingConstants.RIGHT);
        interfac.setHorizontalAlignment(SwingConstants.RIGHT);
        souceIP.setHorizontalAlignment(SwingConstants.RIGHT);
        destIP.setHorizontalAlignment(SwingConstants.RIGHT);
        soucePort.setHorizontalAlignment(SwingConstants.RIGHT);
        destPort.setHorizontalAlignment(SwingConstants.RIGHT);
        state.setHorizontalAlignment(SwingConstants.RIGHT);
        counter.setHorizontalAlignment(SwingConstants.RIGHT);

        match.add(protocol);
        match.add(protocolCheck);
        match.add(interfac);
        match.add(interfaceCheck);
        match.add(souceIP);
        match.add(sIP);
        match.add(destIP);
        match.add(dIP);
        match.add(soucePort);
        match.add(sP);
        match.add(destPort);
        match.add(dP);
        match.add(state);
        match.add(stateCheck);
        match.add(counter);
        match.add(counterEnable);

        match.setBorder(BorderFactory.createTitledBorder("Критерии"));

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


}
