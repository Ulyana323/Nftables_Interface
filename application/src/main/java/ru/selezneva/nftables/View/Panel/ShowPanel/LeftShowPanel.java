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

public class LeftShowPanel extends JPanel {
    PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    JPanel choicePanel;
    JPanel statusPanel;
    private final ShowPanel owner;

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
      //  createStatusPanel();
        setLayout(new BorderLayout());
        add(choicePanel, BorderLayout.NORTH);
     //   add(statusPanel, BorderLayout.SOUTH);
        setBackground(Colors.DIALOG_BACKGROUND.getColor());
        setBorder(BorderFactory.createLoweredBevelBorder());
    }

    private void initListeners() {
        pcs.addPropertyChangeListener(MainController.get());
        tables.addActionListener(e -> {
            pcs.firePropertyChange("updateRulesTable", 0, tables.getSelectedItem());
            owner.updateRules();
        });
        chains.addActionListener(e -> {
            pcs.firePropertyChange("updateRulesChain", 0, chains.getSelectedItem());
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

//    private void createStatusPanel() {
//        ButtonGroup status = new ButtonGroup();
//        JRadioButton active = new JRadioButton("активна");
//        JRadioButton nonactive = new JRadioButton("неактивна");
//        status.add(active);
//        status.add(nonactive);
//
//        JPanel bottomLeft = new JPanel();
//        GridLayout gridLayout = new GridLayout(2, 1, 5, 5);
//        bottomLeft.setLayout(gridLayout);
//
//        bottomLeft.add(active);
//        bottomLeft.add(nonactive);
//
//        statusPanel = bottomLeft;
//
//    }
}
