//package ru.selezneva.nftables.View;
//
//import ru.selezneva.nftables.View.Panel.PanelSwitcher;
//
//import javax.swing.*;
//import javax.swing.text.MaskFormatter;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.text.ParseException;
//
//public class RuleBuilderPanel extends JPanel {
//
//    private final PanelSwitcher panelSwitcher = PanelSwitcher.get();
//
//    private String[] families = {"ipv4", "ipv6", "arp", "inet", "bridge", "netdev"};
//    private String[] tables = {"table1", "table2", "table3"};
//    private String[] chains = {"chain1:base", "chain2:base", "chain3:regular"};
//    private String[] protocols = {"tcp", "udp", "icmp", "любой"};
//    private String[] interfaces = {"eth0"};
//    private String[] states = {"established", "new"};
//    private String[] action = {"accept", "drop", "reject", "jump", "return"};
//    private String[] dop = {"TTL/HopLimit", "DSCP/TOS", "Длина пакета", "Фрагменты"};
//
//    private String[] level = {"info", "warn", "severe"};
//
//
//    public RuleBuilderPanel() throws ParseException {
//        setLayout(new GridBagLayout());
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.fill = GridBagConstraints.BOTH;
//        gbc.insets = new Insets(5, 5, 5, 5);
//
//        // Панель выбора таблицы
//        gbc.gridx = 0;
//        gbc.gridy = 0;
//        gbc.gridwidth = 2;
//        gbc.weightx = 1.0;
//        gbc.weighty = 0.1;
//        JPanel table = createTablePanel();
//        add(createTablePanel(), gbc);
//
//
//        // Сетевой уровень
//        gbc.gridy = 1;
//        gbc.gridx = 0;
//        gbc.gridwidth = 1;
//        gbc.weighty = 0.3;
//        add(createNetCriteriaPanel(), gbc);
//
//        // Транспортный уровень
//        gbc.gridx = 1;
//        add(createTransportCriteriaPanel(), gbc);
//
//        // Канальный уровень
//        gbc.gridy = 2;
//        gbc.gridx = 0;
//        add(createChanneCriteriaPanel(), gbc);
//
//        // Состояние
//        gbc.gridx = 1;
//        add(createStatePanel(), gbc);
//
//        // Вердикт
//        gbc.gridy = 3;
//        gbc.gridx = 0;
//        gbc.gridwidth = 2;
//        gbc.weighty = 0.2;
//        add(createVerdictPanel(), gbc);
//
//        // Кнопки сохранения
//        gbc.gridy = 4;
//        gbc.weighty = 0.1;
//        add(createButtonPanel(), gbc);
//    }
//
//    public JPanel createTablePanel() {
//        JPanel choice = new JPanel(new GridBagLayout());
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//        gbc.insets = new Insets(2, 5, 2, 5);
//        gbc.weightx = 0.5;
//
//        // Протокол
//        gbc.gridx = 0;
//        gbc.gridy = 0;
//        gbc.anchor = GridBagConstraints.EAST;
//        choice.add(new JLabel("Протокол:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.anchor = GridBagConstraints.WEST;
//        JComboBox<String> fam = new JComboBox<>(families);
//        fam.setPreferredSize(new Dimension(120, 25));
//        choice.add(fam, gbc);
//
//        // Таблица
//        gbc.gridx = 2;
//        gbc.anchor = GridBagConstraints.EAST;
//        choice.add(new JLabel("Таблица:"), gbc);
//
//        gbc.gridx = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JComboBox<String> th = new JComboBox<>(tables);
//        th.setPreferredSize(new Dimension(120, 25));
//        choice.add(th, gbc);
//
//        // Цепочка
//        gbc.gridx = 4;
//        gbc.anchor = GridBagConstraints.EAST;
//        choice.add(new JLabel("Цепочка:"), gbc);
//
//        gbc.gridx = 5;
//        gbc.anchor = GridBagConstraints.WEST;
//        JComboBox<String> ch = new JComboBox<>(chains);
//        ch.setPreferredSize(new Dimension(150, 25));
//        choice.add(ch, gbc);
//
//        gbc.gridx = 6;
//        gbc.anchor = GridBagConstraints.EAST;
//        choice.add(new JLabel("Хук:"), gbc);
//
//        gbc.gridx = 7;
//        gbc.anchor = GridBagConstraints.WEST;
//        JComboBox<String> kh = new JComboBox<>();
//        ch.setPreferredSize(new Dimension(150, 25));
//        choice.add(kh, gbc);
//
//
//        // Приоритет
//        gbc.gridx = 8;
//        gbc.anchor = GridBagConstraints.EAST;
//        choice.add(new JLabel("Приоритет:"), gbc);
//
//        gbc.gridx = 9;
//        gbc.anchor = GridBagConstraints.WEST;
//        JSpinner jSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
//        jSpinner.setPreferredSize(new Dimension(80, 25));
//        choice.add(jSpinner, gbc);
//
//        return choice;
//    }
//
//    public JPanel createNetCriteriaPanel() throws ParseException {
//        JPanel match = new JPanel(new GridBagLayout());
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//        gbc.insets = new Insets(3, 3, 3, 3);
//        gbc.weightx = 1.0;
//
//        int row = 0;
//
//        // Протокол
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        gbc.gridwidth = 1;
//        match.add(new JLabel("Протокол:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JComboBox<String> protocolCheck = new JComboBox<>(protocols);
//        protocolCheck.setPreferredSize(new Dimension(150, 25));
//        match.add(protocolCheck, gbc);
//
//        row++;
//
//        // IP отправителя
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 1;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JLabel("IP отправителя:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField sIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
//        sIP.setColumns(15);
//        match.add(sIP, gbc);
//
//        row++;
//
//        // IP получателя
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 1;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JLabel("IP получателя:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField dIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
//        dIP.setColumns(15);
//        match.add(dIP, gbc);
//
//        row++;
//
//        // Порт отправителя
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 1;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JLabel("Порт отправителя:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 1;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField sP = new JFormattedTextField(new MaskFormatter("####"));
//        sP.setColumns(6);
//        match.add(sP, gbc);
//
//        // Порт получателя
//        gbc.gridx = 2;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JLabel("Порт получателя:"), gbc);
//
//        gbc.gridx = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField dP = new JFormattedTextField(new MaskFormatter("#####"));
//        dP.setColumns(6);
//        match.add(dP, gbc);
//
//        row++;
//
//        // Дополнительно заголовок
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        match.add(new JLabel("Дополнительно"), gbc);
//
//        row++;
//
//        // Дополнительные поля
//        for (int i = 0; i < dop.length; i++) {
//            gbc.gridx = 0;
//            gbc.gridy = row + i;
//            gbc.gridwidth = 1;
//            gbc.anchor = GridBagConstraints.EAST;
//            match.add(new JLabel(dop[i]), gbc);
//
//            if (i % 2 == 0) {
//                gbc.gridx = 1;
//                gbc.anchor = GridBagConstraints.WEST;
//                match.add(new JFormattedTextField(), gbc);
//            } else {
//                gbc.gridx = 2;
//                gbc.anchor = GridBagConstraints.EAST;
//                match.add(new JLabel(""), gbc);
//
//                gbc.gridx = 3;
//                gbc.anchor = GridBagConstraints.WEST;
//                match.add(new JComboBox<>(), gbc);
//            }
//        }
//
//        row += dop.length;
//
//        // Логика условий
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        match.add(new JLabel("Логика условий"), gbc);
//
//        row++;
//
//        // Радиокнопки логики
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        gbc.fill = GridBagConstraints.NONE;
//
//        JPanel logicPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
//        ButtonGroup bg = new ButtonGroup();
//        for (String logicItem : logic) {
//            JRadioButton jRadioButton = new JRadioButton(logicItem);
//            logicPanel.add(jRadioButton);
//            bg.add(jRadioButton);
//        }
//        match.add(logicPanel, gbc);
//
//        row++;
//
//        // Кнопки навигации
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        gbc.fill = GridBagConstraints.NONE;
//
//        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
//        JButton prev = new JButton("назад");
//        JButton next = new JButton("далее");
//        buttonPanel.add(prev);
//        buttonPanel.add(next);
//        match.add(buttonPanel, gbc);
//
//        match.setBorder(BorderFactory.createTitledBorder("Сетевой уровень IPV4/IPV6"));
//        return match;
//    }
//
//    public JPanel createTransportCriteriaPanel() throws ParseException {
//        JPanel match = new JPanel(new GridBagLayout());
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//        gbc.insets = new Insets(3, 3, 3, 3);
//        gbc.weightx = 1.0;
//
//        int row = 0;
//
//        // Заголовок TCP/UDP
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        match.add(new JLabel("Для TCP/UDP:"), gbc);
//        row++;
//
//        // Порт источника
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 1;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JLabel("Порт источника:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField sP = new JFormattedTextField(new MaskFormatter("####"));
//        sP.setColumns(6);
//        match.add(sP, gbc);
//
//        gbc.gridx = 2;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JLabel("Диапазон:"), gbc);
//
//        gbc.gridx = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField sdP = new JFormattedTextField(new MaskFormatter("######-#####"));
//        sdP.setColumns(12);
//        match.add(sdP, gbc);
//        row++;
//
//        // Порт назначения
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JLabel("Порт назначения:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField dP = new JFormattedTextField(new MaskFormatter("#####"));
//        dP.setColumns(6);
//        match.add(dP, gbc);
//
//        gbc.gridx = 2;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JLabel("Диапазон:"), gbc);
//
//        gbc.gridx = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField ddP = new JFormattedTextField(new MaskFormatter("#####-#####"));
//        ddP.setColumns(12);
//        match.add(ddP, gbc);
//        row++;
//
//        // Флаги TCP
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.NORTHEAST;
//        gbc.fill = GridBagConstraints.NONE;
//        match.add(new JLabel("Для TCP пропускать флаги:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//
//        JPanel flagsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
//        for (String flag : tcpFlags) {
//            flagsPanel.add(new JCheckBox(flag));
//        }
//        match.add(flagsPanel, gbc);
//        row++;
//
//        // Опции
//        gbc.gridwidth = 1;
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        gbc.fill = GridBagConstraints.NONE;
//        match.add(new JLabel("Опции:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        match.add(new JCheckBox("MSS"), gbc);
//        row++;
//
//        // Заголовок ICMP
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        match.add(new JLabel("Для ICMP"), gbc);
//        row++;
//
//        // Тип ICMP
//        gbc.gridwidth = 1;
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JCheckBox("Тип"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JComboBox<String> typeCombo = new JComboBox<>();
//        typeCombo.setPreferredSize(new Dimension(150, 25));
//        match.add(typeCombo, gbc);
//        row++;
//
//        // Код ICMP
//        gbc.gridwidth = 1;
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JCheckBox("Код"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JComboBox<String> codeCombo = new JComboBox<>();
//        codeCombo.setPreferredSize(new Dimension(150, 25));
//        match.add(codeCombo, gbc);
//        row++;
//
//        // Кнопки навигации
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        gbc.fill = GridBagConstraints.NONE;
//
//        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
//        JButton prev = new JButton("назад");
//        JButton next = new JButton("далее");
//        buttonPanel.add(prev);
//        buttonPanel.add(next);
//        match.add(buttonPanel, gbc);
//
//        match.setBorder(BorderFactory.createTitledBorder("Транспортные протоколы"));
//        return match;
//    }
//
//    public JPanel createChanneCriteriaPanel() throws ParseException {
//        JPanel match = new JPanel(new GridBagLayout());
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//        gbc.insets = new Insets(3, 3, 3, 3);
//        gbc.weightx = 1.0;
//
//        int row = 0;
//
//        // MAC адрес источника
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JCheckBox("MAC адрес источника:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField sMAc = new JFormattedTextField(new MaskFormatter("##:##:##:##:##:##"));
//        sMAc.setColumns(20);
//        match.add(sMAc, gbc);
//        row++;
//
//        // MAC адрес назначения
//        gbc.gridwidth = 1;
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JCheckBox("MAC адрес назначения:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JTextField dMac = new JFormattedTextField(new MaskFormatter("##:##:##:##:##:##"));
//        dMac.setColumns(20);
//        match.add(dMac, gbc);
//        row++;
//
//        // Заголовок ARP
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        match.add(new JLabel("Для ARP:"), gbc);
//        row++;
//
//        // Операция ARP
//        gbc.gridwidth = 1;
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JCheckBox("Операция"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JComboBox<String> opCombo = new JComboBox<>();
//        opCombo.setPreferredSize(new Dimension(150, 25));
//        match.add(opCombo, gbc);
//        row++;
//
//        // IP отправителя ARP
//        gbc.gridwidth = 1;
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JCheckBox("IP отправителя"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        JComboBox<String> ipCombo = new JComboBox<>();
//        ipCombo.setPreferredSize(new Dimension(150, 25));
//        match.add(ipCombo, gbc);
//        row++;
//
//        // Кнопки навигации
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        gbc.fill = GridBagConstraints.NONE;
//
//        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
//        JButton prev = new JButton("назад");
//        JButton next = new JButton("далее");
//        buttonPanel.add(prev);
//        buttonPanel.add(next);
//        match.add(buttonPanel, gbc);
//
//        match.setBorder(BorderFactory.createTitledBorder("Канальный уровень"));
//        return match;
//    }
//
//    public JPanel createStatePanel() throws ParseException {
//        JPanel match = new JPanel(new GridBagLayout());
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//        gbc.insets = new Insets(3, 3, 3, 3);
//        gbc.weightx = 1.0;
//
//        int row = 0;
//
//        // Состояние
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JCheckBox("Состояние:"), gbc);
//        row++;
//
//        // Чекбоксы состояний
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.WEST;
//
//        JPanel statePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
//        statePanel.add(new JCheckBox("Новое (new)"));
//        statePanel.add(new JCheckBox("Установленное (established)"));
//        statePanel.add(new JCheckBox("Связанное (related)"));
//        statePanel.add(new JCheckBox("Некорректное (invalid)"));
//        match.add(statePanel, gbc);
//        row++;
//
//        // Направление
//        gbc.gridwidth = 1;
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.anchor = GridBagConstraints.EAST;
//        match.add(new JCheckBox("Направление:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//
//        JPanel directionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
//        ButtonGroup bg = new ButtonGroup();
//        JRadioButton s = new JRadioButton("Исходное");
//        JRadioButton d = new JRadioButton("Ответное");
//        bg.add(s);
//        bg.add(d);
//        directionPanel.add(s);
//        directionPanel.add(d);
//        match.add(directionPanel, gbc);
//        row++;
//
//        // Кнопки навигации
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.gridwidth = 4;
//        gbc.anchor = GridBagConstraints.CENTER;
//        gbc.fill = GridBagConstraints.NONE;
//
//        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
//        JButton prev = new JButton("назад");
//        JButton next = new JButton("далее");
//        buttonPanel.add(prev);
//        buttonPanel.add(next);
//        match.add(buttonPanel, gbc);
//
//        match.setBorder(BorderFactory.createTitledBorder("Состояние (contrack)"));
//        return match;
//    }
//
//    public JPanel createVerdictPanel() {
//        JPanel act = new JPanel(new GridBagLayout());
//        GridBagConstraints constraints = new GridBagConstraints();
//        constraints.fill = GridBagConstraints.HORIZONTAL;
//        constraints.insets = new Insets(5, 5, 5, 5);
//        constraints.weightx = 1.0;
//
//        int row = 0;
//
//        // Радиокнопки вердикта
//        constraints.gridx = 0;
//        constraints.gridy = row;
//        constraints.gridwidth = 4;
//        constraints.anchor = GridBagConstraints.CENTER;
//
//        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
//        ButtonGroup btg = new ButtonGroup();
//
//        String[] verdicts = {"accept", "drop", "reject", "jump", "return"};
//        for (String verdict : verdicts) {
//            JRadioButton rb = new JRadioButton(verdict);
//            radioPanel.add(rb);
//            btg.add(rb);
//        }
//        act.add(radioPanel, constraints);
//        row++;
//
//        // Перейти к цепочке
//        constraints.gridwidth = 1;
//        constraints.gridx = 0;
//        constraints.gridy = row;
//        constraints.anchor = GridBagConstraints.EAST;
//        act.add(new JLabel("Перейти к цепочке:"), constraints);
//
//        constraints.gridx = 1;
//        constraints.gridwidth = 3;
//        constraints.anchor = GridBagConstraints.WEST;
//        JComboBox<String> chainCheck = new JComboBox<>(chains);
//        chainCheck.setPreferredSize(new Dimension(200, 25));
//        act.add(chainCheck, constraints);
//        row++;
//
//        // Префикс лога
//        constraints.gridwidth = 1;
//        constraints.gridx = 0;
//        constraints.gridy = row;
//        constraints.anchor = GridBagConstraints.EAST;
//        JCheckBox logPrefx = new JCheckBox("Префикс лога:");
//        act.add(logPrefx, constraints);
//
//        constraints.gridx = 1;
//        constraints.gridwidth = 3;
//        constraints.anchor = GridBagConstraints.WEST;
//        JTextField prefix = new JTextField();
//        prefix.setColumns(20);
//        act.add(prefix, constraints);
//        row++;
//
//        // Уровень логирования
//        constraints.gridwidth = 1;
//        constraints.gridx = 0;
//        constraints.gridy = row;
//        constraints.anchor = GridBagConstraints.EAST;
//        JCheckBox logLevel = new JCheckBox("Уровень логирования:");
//        act.add(logLevel, constraints);
//
//        constraints.gridx = 1;
//        constraints.gridwidth = 3;
//        constraints.anchor = GridBagConstraints.WEST;
//        JComboBox<String> logLevelCheck = new JComboBox<>(states);
//        logLevelCheck.setPreferredSize(new Dimension(150, 25));
//        act.add(logLevelCheck, constraints);
//
//        act.setBorder(BorderFactory.createTitledBorder("Вердикт"));
//        return act;
//    }
//
//    private JPanel createButtonPanel() {
//        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
//
//        JButton esc = new JButton("Назад");
//        esc.addActionListener((ActionEvent e) -> {
//            panelSwitcher.switchIt("show");
//        });
//
//        JButton save = new JButton("Сохранить правила");
//        save.setPreferredSize(new Dimension(150, 30));
//        esc.setPreferredSize(new Dimension(100, 30));
//
//        bottom.add(esc);
//        bottom.add(save);
//
//        return bottom;
//    }
//}