package ru.selezneva.iptables.View.Panel.ShowPanel;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JPanel;

import java.beans.PropertyChangeSupport;

import java.util.Objects;

import lombok.Getter;

import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.Model.Chain;
import ru.selezneva.iptables.Model.criteria.RuleCriteriaModel;
import ru.selezneva.iptables.View.Design.DesignUtill;
import ru.selezneva.iptables.View.Design.enums.Colors;


public class LeftShowPanel extends JPanel {
    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private JPanel choicePanel;
    private final ShowPanel owner;

    @Getter
    private String selectedChain = "INPUT";
    @Getter
    private String selectedTable = "filter";


    @Getter
    private final RuleCriteriaModel model = RuleCriteriaModel.builder().build();
    private final String[] tableNames = {"filter", "mangle", "nat"};
    private JComboBox<String> chains;
    private final JComboBox<String> tables = new JComboBox<>(tableNames);

    /**
     * Конструктор.
     * @param owner родительская панель
     */
    public LeftShowPanel(final ShowPanel owner) {
        this.owner = owner;
        initChains();
        initLayout();
        initListeners();

    }

    private void initLayout() {
        createChoicePanel();
        setLayout(new BorderLayout());
        add(choicePanel, BorderLayout.NORTH);
        setBackground(Colors.DIALOG_BACKGROUND.getColor());
        setBorder(BorderFactory.createLoweredBevelBorder());
    }

    private void initListeners() {
        pcs.addPropertyChangeListener(MainController.get());
        tables.addActionListener(e -> {
            updateRuleListWhenChangeChoice();
        });
        chains.addActionListener(e -> {
            updateRuleListWhenChangeChoice();
        });
    }

    private void updateRuleListWhenChangeChoice() {
        selectedTable = Objects.requireNonNull(tables.getSelectedItem()).toString();
        selectedChain = Objects.requireNonNull(chains.getSelectedItem()).toString();
        pcs.firePropertyChange("updateRulesList", 0, selectedTable);
        owner.updateRules();
    }

    private void createChoicePanel() {
        JPanel choice = new JPanel();
        choice.setBackground(Colors.DIALOG_BACKGROUND.getColor());
        GridLayout gridLayout = new GridLayout(2, 1, 20, 0);
        choice.setLayout(gridLayout);

        choice.add(tables);
        choice.add(chains);

        DesignUtill.setDefaultInputDesign(tables, chains);

        choice.setAlignmentX(Component.LEFT_ALIGNMENT);
        choicePanel = choice;
    }

    private void initChains() {
        String[] chains = new String[model.getChains().size()];
        for (int i = 0; i < chains.length; i++) {
            Chain curChain = (Chain) model.getChains().get(i);
            chains[i] = curChain.getChainName();
        }
        this.chains = new JComboBox<>(chains);
    }

}
