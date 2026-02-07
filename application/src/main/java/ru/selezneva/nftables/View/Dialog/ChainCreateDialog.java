package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Design.DesignComponentsFactory;
import ru.selezneva.nftables.View.Design.enums.ButtonTypes;

import javax.swing.*;
import java.awt.*;

public class ChainCreateDialog extends BaseDialog implements UserChoiceDataSupplier {

    private final String[] policyNames = {"ACCEPT","DROP","REJECT","LOG"};

    private final String[] tableNames = {"FILTER", "NAT", "MANGLE"};
    JFormattedTextField chainName = new JFormattedTextField("Название");
    private final JButton yes = DesignComponentsFactory.createDesignedButton("Создать", ButtonTypes.ENTER);
    private final JButton no = DesignComponentsFactory.createDesignedButton("Отмена", ButtonTypes.EXIT);

    private final JCheckBox policy = new JCheckBox("Политика по умолчанию");
    private final JComboBox<String> tables = new JComboBox<>(tableNames);
    private final JComboBox<String> politics = new JComboBox<>(policyNames);

    public ChainCreateDialog(JFrame owner) {
        super("Создание новой цепочки: ", owner);
        initView();
        initListeners();
    }

    private void initListeners() {
        no.addActionListener(e -> {
            if (e.getSource().equals(no)) {
                this.setVisible(false);
            }
        });
    }

    private void initView() {
        JPanel createTablePanel = new JPanel();
        createTablePanel.setLayout(new GridBagLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(no);
        buttonPanel.add(yes);

        createTablePanel.add(new JLabel("Таблица"), new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(tables, new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(new JLabel("Название новой цепочки"), new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(chainName, new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(policy, new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));
        policy.setToolTipText("Определяет действие, применяемое к пакетам не попавшим под действие ни одного из правил в цепочке");

        createTablePanel.add(politics, new GridBagConstraints(1, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(buttonPanel, new GridBagConstraints(1, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        add(createTablePanel);
        pack();
        revalidate();
    }

    @Override
    public UserChoiceDataConsumer gatherData() {
        return null;
    }
}
