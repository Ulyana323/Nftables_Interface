package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import com.google.common.collect.ImmutableList;
import lombok.Getter;
import ru.selezneva.nftables.Model.Chain;
import ru.selezneva.nftables.Model.criteria.CommonCriteriaModel;
import ru.selezneva.nftables.Model.criteria.VerdictCriteriaModel;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataSupplier;
import ru.selezneva.nftables.Controller.RuleCreateController;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class VerdictCriteriaPanel extends BasePanel implements NewRuleDataSupplier {

    public PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        pcs.addPropertyChangeListener(pcl);
    }

    public void removePropertyChangeListener(PropertyChangeListener pcl) {
        pcs.removePropertyChangeListener(pcl);
    }
    @Getter
    private  VerdictCriteriaModel model= VerdictCriteriaModel.Builder().build();

    private CommonCriteriaModel criteriaModel = CommonCriteriaModel.Builder().build();

    private List<JRadioButton> targetsList= new LinkedList<>();

    JRadioButton acceptRudioButton = new JRadioButton("accept");
    JRadioButton dropRudioButton = new JRadioButton("drop");
    JRadioButton rejectRudioButton = new JRadioButton("reject");
    JRadioButton jumpRudioButton = new JRadioButton("jump");
    JRadioButton logRudioButton = new JRadioButton("log");
    JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
    ButtonGroup btg = new ButtonGroup();
    JTextField prefixField = new JTextField();
    JCheckBox logLevelCheckBox = new JCheckBox("Уровень логирования:");
    JCheckBox logPrefxCheckBox = new JCheckBox("Префикс лога:");
    JCheckBox toChainCheckBox = new JCheckBox("Перейти к цепочке:");
    private String[] states = {"established", "new"};
    JComboBox<String> logLevelCheck = new JComboBox<>(states);
    private String[] chains = {"chain1:base", "chain2:base", "chain3:regular"};
    JComboBox<String> chain;
    JButton next = new JButton("Создать правило");
    JButton back = new JButton("назад");

    public VerdictCriteriaPanel() throws IOException {
        initChains();
        initView();
        initListeners();

    }
    private void initChains() throws IOException {
        String[] chains = new String[criteriaModel.getChains().size()];
        for (int i = 0; i < criteriaModel.getChains().size(); i++) {
            Chain curChain = (Chain) criteriaModel.getChains().get(i);
            chains[i] = curChain.getChainName();
        }
        this.chain = new JComboBox<>(chains);
    }

    private void initView() {
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(5, 5, 5, 5);
        constraints.weightx = 1.0;

        int row = 0;

        // Радиокнопки вердикта
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.gridwidth = 4;
        constraints.anchor = GridBagConstraints.CENTER;


        radioPanel.add(acceptRudioButton);
        targetsList.add(acceptRudioButton);

        radioPanel.add(dropRudioButton);
        targetsList.add(dropRudioButton);

        radioPanel.add(rejectRudioButton);
        targetsList.add(rejectRudioButton);

        radioPanel.add(logRudioButton);
        targetsList.add(logRudioButton);

        radioPanel.add(jumpRudioButton);
        targetsList.add(jumpRudioButton);

        btg.add(acceptRudioButton);
        btg.add(dropRudioButton);
        btg.add(rejectRudioButton);
        btg.add(logRudioButton);
        btg.add(jumpRudioButton);

        add(radioPanel, constraints);
        row++;

        // Перейти к цепочке
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(toChainCheckBox, constraints);

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        chain.setPreferredSize(new Dimension(200, 25));
        add(chain, constraints);

        row++;

        // Префикс лога
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(logPrefxCheckBox, constraints);

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        prefixField.setColumns(20);
        add(prefixField, constraints);

        row++;

        // Уровень логирования
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(logLevelCheckBox, constraints);

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        logLevelCheck.setPreferredSize(new Dimension(150, 25));
        add(logLevelCheck, constraints);
        row++;

        add(new JSeparator(), new GridBagConstraints(0, row, 4, 1, 1.0, 0.0,
                GridBagConstraints.LINE_END, GridBagConstraints.BOTH, new Insets(15, 1, 3, 1), 0, 0));
        row++;
        add(next, new GridBagConstraints(2, row+1, 1, 1, 1.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(20, 1, 0, 1), 0, 0));

        setBorder(BorderFactory.createTitledBorder("Вердикт"));
    }

    private void initListeners() {
        PanelUtill.initCheckBoxlistener(logLevelCheckBox, Collections.singletonList(logLevelCheck));
        PanelUtill.initCheckBoxlistener(logPrefxCheckBox, Collections.singletonList(prefixField));
        PanelUtill.initCheckBoxlistener(toChainCheckBox, Collections.singletonList(chain));
        PanelUtill.initRadioButtonlistener(logRudioButton, ImmutableList.of(logLevelCheckBox,logPrefxCheckBox));
        PanelUtill.initRadioButtonlistener(jumpRudioButton, ImmutableList.of(toChainCheckBox, chain));
        addPropertyChangeListener(RuleCreateController.get());
        jumpRudioButton.addActionListener(e->{
            if(jumpRudioButton.isSelected()){
                logLevelCheckBox.setSelected(false);
                logPrefxCheckBox.setSelected(false);
            }
        });
        logRudioButton.addActionListener(e->{
            if(logRudioButton.isSelected()){
                toChainCheckBox.setSelected(false);
            }
        });
        acceptRudioButton.addActionListener(e->{
            if(acceptRudioButton.isSelected()){
                logLevelCheckBox.setSelected(false);
                logPrefxCheckBox.setSelected(false);
                toChainCheckBox.setSelected(false);
            }
        });
        rejectRudioButton.addActionListener(e->{
            if(rejectRudioButton.isSelected()){
                logLevelCheckBox.setSelected(false);
                logPrefxCheckBox.setSelected(false);
                toChainCheckBox.setSelected(false);
            }
        });
        dropRudioButton.addActionListener(e->{
            if(dropRudioButton.isSelected()){
                logLevelCheckBox.setSelected(false);
                logPrefxCheckBox.setSelected(false);
                toChainCheckBox.setSelected(false);
            }
        });
        next.addActionListener((ActionEvent e) ->{
            if(e.getSource().equals(next)){
                pcs.firePropertyChange("AddRule",0,1);
            }
        });
    }

    @Override
    public NewRuleDataConsumer gatherDataOfNewRule() {
        this.model = VerdictCriteriaModel.Builder()
               .toChain((String) PanelUtill.getSelectedCriteriaComboBoxValue(toChainCheckBox, chain))
                .log_prefix(PanelUtill.getSelectedCriteriaFieldValue(logPrefxCheckBox,prefixField))
                .log_level((String) PanelUtill.getSelectedCriteriaComboBoxValue(logLevelCheckBox,logLevelCheck))
                .target(PanelUtill.getChoiceFromRadioButtons(targetsList))
                .build();
        return this.model;
    }
}
