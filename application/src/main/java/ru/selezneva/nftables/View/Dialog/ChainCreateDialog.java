package ru.selezneva.nftables.View.Dialog;

import javax.swing.*;
import java.awt.*;

public class ChainCreateDialog extends BaseDialog {
    JFormattedTextField tableName = new JFormattedTextField("Название");
    JButton yes = new JButton("Создать");
    JButton no = new JButton("Отмена");
    JRadioButton base = new JRadioButton("Базовая");
    JRadioButton custom = new JRadioButton("Пользовательская");
    private final JSpinner priority = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
    private final JComboBox<String> hook = new JComboBox<>();
    private final JComboBox<String> politics = new JComboBox<>();


    public ChainCreateDialog(JFrame owner) {
        super("Создание новой цепочки: ", owner);
        setResizable(false);
        JPanel createTablePanel = new JPanel();
        createTablePanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.5;
        gbc.gridwidth = 2;
        createTablePanel.add(new JLabel("Название новой цепочки"), gbc);
        gbc.gridx = 2;
        gbc.gridwidth = 2;
        createTablePanel.add(tableName, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        createTablePanel.add(new JLabel("Тип цепочки"), gbc);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(base);
        buttonGroup.add(custom);

        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        createTablePanel.add(base, gbc);
        gbc.gridx = 3;
        createTablePanel.add(custom, gbc);
        gbc.gridx = 2;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        createTablePanel.add(no, gbc);
        gbc.gridx = 3;
        gbc.gridwidth = 1;
        createTablePanel.add(yes, gbc);
        no.addActionListener(e -> {
            if (e.getSource().equals(no)) {
                this.setVisible(false);
            }
        });

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        createTablePanel.add(new JLabel("Хук:"), gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        createTablePanel.add(hook, gbc);

        // Приоритет
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        createTablePanel.add(new JLabel("Приоритет:"), gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        createTablePanel.add(priority, gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        createTablePanel.add(new JLabel("Политика по умолчанию:"), gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        createTablePanel.add(politics, gbc);

        gbc.gridx = 2;
        gbc.gridy += 1;
        gbc.gridwidth = 1;
        createTablePanel.add(no, gbc);
        gbc.gridx = 3;
        gbc.gridwidth = 1;
        createTablePanel.add(yes, gbc);
        no.addActionListener(e -> {
            if (e.getSource().equals(no)) {
                this.setVisible(false);
            }
        });
        initListeners();
        getContentPane().add(createTablePanel);
        setSize(450, 250);
        setResizable(false);
    }

    private void initListeners(){
        custom.addActionListener(e->{
            hook.setEnabled(!custom.isSelected());
            priority.setEnabled(!custom.isSelected());
        });
        base.addActionListener(e->{
            hook.setEnabled(base.isSelected());
            priority.setEnabled(base.isSelected());
        });
    }
}
