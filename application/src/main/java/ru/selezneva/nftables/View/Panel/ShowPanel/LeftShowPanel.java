package ru.selezneva.nftables.View.Panel.ShowPanel;

import lombok.Getter;
import ru.selezneva.nftables.Controller.MainController;
import ru.selezneva.nftables.Model.Chain;
import ru.selezneva.nftables.Model.criteria.RuleCriteriaModel;
import ru.selezneva.nftables.View.Design.DesignUtill;
import ru.selezneva.nftables.View.Design.enums.Colors;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeSupport;
import java.util.Objects;

public class LeftShowPanel extends JPanel {
    PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    JPanel choicePanel;
    private final ShowPanel owner;

    @Getter
    private String selectedChain = "INPUT";
    @Getter
    private String selectedTable= "filter";


    @Getter
    private RuleCriteriaModel model = RuleCriteriaModel.builder().build();
    private String[] tableNames = {"filter", "mangle", "nat"};
    JComboBox<String> chains;
    JComboBox<String> tables = new JComboBox<>(tableNames);


    public LeftShowPanel(ShowPanel owner) {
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
            pcs.firePropertyChange("updateRulesTable", 0, tables.getSelectedItem());
            selectedTable = Objects.requireNonNull(tables.getSelectedItem()).toString();
            owner.updateRules();
        });
        chains.addActionListener(e -> {
            pcs.firePropertyChange("updateRulesChain", 0, chains.getSelectedItem());
            selectedChain = Objects.requireNonNull(chains.getSelectedItem()).toString();
            owner.updateRules();
        });
    }

    private void createChoicePanel() {
        JPanel choice = new JPanel();
        choice.setBackground(Colors.DIALOG_BACKGROUND.getColor());
        GridLayout gridLayout = new GridLayout(2, 1, 20, 0);
        choice.setLayout(gridLayout);

        choice.add(tables);
        choice.add(chains);

        DesignUtill.setDefaultInputDesign(tables,chains);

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
