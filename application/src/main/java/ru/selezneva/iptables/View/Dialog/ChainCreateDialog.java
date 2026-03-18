package ru.selezneva.iptables.View.Dialog;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import java.beans.PropertyChangeSupport;

import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.Model.criteria.ChainCriteriaModel;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.iptables.View.Design.DesignComponentsFactory;
import ru.selezneva.iptables.View.Design.enums.ButtonTypes;
import ru.selezneva.iptables.View.Design.enums.Colors;

/**
 * Диалог для операции по созданию цепочки
 */
public class ChainCreateDialog extends BaseDialog implements UserChoiceDataSupplier {
    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private final String[] policyNames = {"ACCEPT", "DROP", "REJECT", "LOG"};
    private final String[] tableNames = {"filter", "nat", "mangle"};
    private JFormattedTextField chainName = DesignComponentsFactory.createDesignedTextField("Название", true);
    private final JButton yes = DesignComponentsFactory.createDesignedButton("Создать", ButtonTypes.ENTER);
    private final JButton no = DesignComponentsFactory.createDesignedButton("Отмена", ButtonTypes.EXIT);
    private final JCheckBox policy = new JCheckBox("Политика по умолчанию");
    private final JComboBox<String> tables = new JComboBox<>(tableNames);
    private final JComboBox<String> politics = new JComboBox<>(policyNames);
    private ChainCriteriaModel model = ChainCriteriaModel.builder().build();

    /**
     * Конструктор
     *
     * @param owner окно
     */
    public ChainCreateDialog(final JFrame owner) {
        super("Создание новой цепочки: ", owner);
        initView();
        initListeners();
    }

    private void initListeners() {
        pcs.addPropertyChangeListener(MainController.get());
        no.addActionListener(e -> {
            if (e.getSource().equals(no)) {
                this.dispose();
            }
        });
        yes.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(yes)) {
                this.dispose();
                pcs.firePropertyChange("AddChain", 0, 1);
            }
        });
    }

    private void initView() {
        JPanel createTablePanel = new JPanel();
        createTablePanel.setLayout(new GridBagLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        buttonPanel.add(no);
        buttonPanel.add(yes);

        createTablePanel.add(new JLabel("Таблица"), new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(tables, new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));
        tables.setBackground(Color.LIGHT_GRAY);
        tables.setBorder(BorderFactory.createLoweredBevelBorder());

        createTablePanel.add(new JLabel("Название новой цепочки"), new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(chainName, new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(buttonPanel, new GridBagConstraints(1, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(3, 3, 3, 1), 0, 0));

        createTablePanel.setBorder(BorderFactory.createLoweredBevelBorder());
        createTablePanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        add(createTablePanel);
        pack();
        revalidate();
    }

    /**
     * Собрать введенные данные
     *
     * @return UserChoiceDataConsumer
     */
    @Override
    public UserChoiceDataConsumer gatherData() {
        this.model = ChainCriteriaModel.builder()
                .table(this.tables.getSelectedItem().toString())
                .chain(this.chainName.getText())
                .policy(policy.isSelected() ? politics.getSelectedItem().toString() : null)
                .build();
        return model;
    }
}
