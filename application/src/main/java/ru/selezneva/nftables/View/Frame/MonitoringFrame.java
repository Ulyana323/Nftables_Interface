package ru.selezneva.nftables.View.Frame;

import javax.swing.*;
import java.awt.*;

public class MonitoringFrame extends BaseFrame {
    private JComboBox<String> table = new JComboBox<>();
    private JComboBox<String> chain = new JComboBox<>();
    private JButton update = new JButton("Обновить");
    private JButton exit = new JButton("Выйти");
    private JButton reset = new JButton("Сбросить счетчики");
    private JTable monitor;
    private String[] headers = new String[]{"Номер", "Срабатываний", "Байт", "Критерии", "Действие"};

    public MonitoringFrame() {
        super("Мониторинг правил и статистика");
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Таблица: "), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.3;
        table.setPreferredSize(new Dimension(150, 25));
        panel.add(table, gbc);

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Цепочка: "), gbc);

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.3;
        chain.setPreferredSize(new Dimension(150, 25));
        panel.add(chain, gbc);

        gbc.gridx = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.1;
        update.setPreferredSize(new Dimension(100, 25));
        panel.add(update, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 5;
        gbc.gridheight = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 0.5;

        monitor = new JTable(new Object[5][5], headers);
        JScrollPane scrollPane = new JScrollPane(monitor);
        scrollPane.setPreferredSize(new Dimension(650, 150));
        panel.add(scrollPane, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 5;
        gbc.gridheight = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        panel.add(new JLabel("График срабатываний (последний час): "), gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 5;
        gbc.gridheight = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 0.3;

        JPanel graphPanel = new JPanel();
        graphPanel.setBackground(Color.LIGHT_GRAY);
        graphPanel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        graphPanel.add(new JLabel("График срабатываний"));
        panel.add(graphPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 5;
        gbc.gridheight = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        exit.setPreferredSize(new Dimension(100, 30));
        reset.setPreferredSize(new Dimension(250, 30));
        buttonPanel.add(exit);
        buttonPanel.add(reset);
        panel.add(buttonPanel, gbc);

        getContentPane().add(panel, BorderLayout.CENTER);

        setSize(new Dimension(800, 600));
        setMinimumSize(new Dimension(700, 500));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);



    }
}
