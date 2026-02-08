package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.Controller.MainController;
import ru.selezneva.nftables.Model.criteria.ChainCriteriaModel;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Design.DesignComponentsFactory;
import ru.selezneva.nftables.View.Design.enums.ButtonTypes;
import ru.selezneva.nftables.View.Design.enums.Colors;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeSupport;

public class ChainCreateDialog extends BaseDialog implements UserChoiceDataSupplier {
    public PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    private final String[] policyNames = {"ACCEPT", "DROP", "REJECT", "LOG"};
    private final String[] tableNames = {"filter", "nat", "mangle"};
    JFormattedTextField chainName = new JFormattedTextField("Название");
    private final JButton yes = DesignComponentsFactory.createDesignedButton("Создать", ButtonTypes.ENTER);
    private final JButton no = DesignComponentsFactory.createDesignedButton("Отмена", ButtonTypes.EXIT);
    private final JCheckBox policy = new JCheckBox("Политика по умолчанию");
    private final JComboBox<String> tables = new JComboBox<>(tableNames);
    private final JComboBox<String> politics = new JComboBox<>(policyNames);
    private ChainCriteriaModel model = ChainCriteriaModel.Builder().build();

    public ChainCreateDialog(JFrame owner) {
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
        buttonPanel.setLayout(new BoxLayout(buttonPanel,BoxLayout.X_AXIS));
        buttonPanel.add(no);
        buttonPanel.add(Box.createRigidArea(new Dimension(10,0)));
        buttonPanel.add(yes);

        createTablePanel.add(new JLabel("Таблица"), new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(tables, new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(new JLabel("Название новой цепочки"), new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(chainName, new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

//        createTablePanel.add(policy, new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
//                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));
//        policy.setToolTipText("Определяет действие, применяемое к пакетам не попавшим под действие ни одного из правил в цепочке");
//        policy.setBackground(Colors.FIELD_FOR_INPUT.getColor());
//
//        createTablePanel.add(politics, new GridBagConstraints(1, 2, 1, 1, 1.0, 0.0,
//                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        createTablePanel.add(buttonPanel, new GridBagConstraints(1, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 2, 0));
        buttonPanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());

        createTablePanel.setBorder(BorderFactory.createLoweredBevelBorder());
        createTablePanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        add(createTablePanel);
        pack();
        revalidate();
    }

    @Override
    public UserChoiceDataConsumer gatherData() {
        this.model = ChainCriteriaModel.Builder()
                .table(this.tables.getSelectedItem().toString())
                .chain(this.chainName.getText())
                .policy(policy.isSelected() ? politics.getSelectedItem().toString() : null)
                .build();
        return model;
    }
}
