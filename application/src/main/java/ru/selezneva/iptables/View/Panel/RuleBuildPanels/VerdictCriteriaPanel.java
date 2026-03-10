package ru.selezneva.iptables.View.Panel.RuleBuildPanels;

import java.awt.event.ActionEvent;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import com.google.common.collect.ImmutableList;

import lombok.Getter;

import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.iptables.View.Design.DesignComponentsFactory;
import ru.selezneva.iptables.View.Design.DesignUtill;
import ru.selezneva.iptables.View.Design.enums.ButtonTypes;
import ru.selezneva.iptables.Model.Chain;
import ru.selezneva.iptables.Model.criteria.CommonCriteriaModel;
import ru.selezneva.iptables.Model.criteria.VerdictCriteriaModel;
import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.View.Panel.BasePanel;
import ru.selezneva.iptables.View.utill.PanelUtill;

/**
 * Панель для ввода значений для параметров действия правила.
 */
public class VerdictCriteriaPanel extends BasePanel implements UserChoiceDataSupplier {

    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private final CommonCriteriaModel criteriaModel = CommonCriteriaModel.builder().build();
    private final List<JRadioButton> targetsList = new LinkedList<>();
    private final JRadioButton acceptRadioButton = new JRadioButton("accept");
    private final JRadioButton dropRadioButton = new JRadioButton("drop");
    private final JRadioButton rejectRadioButton = new JRadioButton("reject");
    private final JRadioButton jumpRadioButton = new JRadioButton("jump");
    private final JRadioButton logRadioButton = new JRadioButton("log");
    private final JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
    private final ButtonGroup btg = new ButtonGroup();
    private final JTextField prefixField = new JTextField();
    private final JCheckBox logLevelCheckBox = new JCheckBox("Уровень логирования:");
    private final JCheckBox logPrefixCheckBox = new JCheckBox("Префикс лога:");
    private final JCheckBox toChainCheckBox = new JCheckBox("Перейти к цепочке:");
    private final String[] states = {"established", "new"};
    private final JComboBox<String> logLevelCheck = new JComboBox<>(states);
    private final JButton next = DesignComponentsFactory.createDesignedButton("Cоздать", ButtonTypes.ENTER);
    @Getter
    private VerdictCriteriaModel model = VerdictCriteriaModel.Builder().build();
    private JComboBox<String> chain;

    /**
     * Конструктор.
     *
     * @throws IOException ошибка при инициализации цепочек
     */
    public VerdictCriteriaPanel() throws IOException {
        super();
        initChains();
        initView();
        initListeners();

    }

    /**
     * .
     *
     * @param pcl the PropertyChangeListener to be added
     */
    public void addPropertyChangeListener(final PropertyChangeListener pcl) {
        pcs.addPropertyChangeListener(pcl);
    }

    private void initChains() {
        String[] chains = new String[criteriaModel.getChains().size()];
        for (int i = 0; i < criteriaModel.getChains().size(); i++) {
            Chain curChain = (Chain) criteriaModel.getChains().get(i);
            chains[i] = curChain.getChainName();
        }
        this.chain = new JComboBox<>(chains);
    }

    private void initView() {
        DesignUtill.setDefaultInputDesign(prefixField, logLevelCheck, chain);

        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(5, 5, 5, 5);
        constraints.weightx = 1.0;

        int row = 0;

        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.gridwidth = 4;
        constraints.anchor = GridBagConstraints.CENTER;

        radioPanel.add(acceptRadioButton);
        targetsList.add(acceptRadioButton);
        acceptRadioButton.setBackground(this.getBackground());

        radioPanel.add(dropRadioButton);
        targetsList.add(dropRadioButton);
        dropRadioButton.setBackground(this.getBackground());

        radioPanel.add(rejectRadioButton);
        targetsList.add(rejectRadioButton);
        rejectRadioButton.setBackground(this.getBackground());

        radioPanel.add(logRadioButton);
        targetsList.add(logRadioButton);
        logRadioButton.setBackground(this.getBackground());

        radioPanel.add(jumpRadioButton);
        targetsList.add(jumpRadioButton);
        jumpRadioButton.setBackground(this.getBackground());

        btg.add(acceptRadioButton);
        btg.add(dropRadioButton);
        btg.add(rejectRadioButton);
        btg.add(logRadioButton);
        btg.add(jumpRadioButton);

        add(radioPanel, constraints);
        radioPanel.setBackground(this.getBackground());
        row++;

        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(toChainCheckBox, constraints);
        toChainCheckBox.setBackground(this.getBackground());

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        chain.setPreferredSize(new Dimension(200, 25));
        add(chain, constraints);

        row++;

        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(logPrefixCheckBox, constraints);
        logPrefixCheckBox.setBackground(this.getBackground());

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        prefixField.setColumns(20);
        add(prefixField, constraints);

        row++;

        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.EAST;
        add(logLevelCheckBox, constraints);
        logLevelCheckBox.setBackground(this.getBackground());

        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.anchor = GridBagConstraints.WEST;
        logLevelCheck.setPreferredSize(new Dimension(150, 25));
        add(logLevelCheck, constraints);

        row++;
        add(next, new GridBagConstraints(3, row, 1, 1, 1.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(10, 1, 10, 5), 0, 0));

        setBorder(BorderFactory.createLoweredBevelBorder());
    }

    private void initListeners() {
        PanelUtill.initCheckBoxListener(logLevelCheckBox, Collections.singletonList(logLevelCheck));
        PanelUtill.initCheckBoxListener(logPrefixCheckBox, Collections.singletonList(prefixField));
        PanelUtill.initCheckBoxListener(toChainCheckBox, Collections.singletonList(chain));
        PanelUtill.initRadioButtonlistener(logRadioButton, ImmutableList.of(logLevelCheckBox, logPrefixCheckBox));
        PanelUtill.initRadioButtonlistener(jumpRadioButton, ImmutableList.of(toChainCheckBox, chain));
        addPropertyChangeListener(MainController.get());
        jumpRadioButton.addActionListener(e -> {
            if (jumpRadioButton.isSelected()) {
                logLevelCheckBox.setSelected(false);
                logPrefixCheckBox.setSelected(false);
            }
        });
        logRadioButton.addActionListener(e -> {
            if (logRadioButton.isSelected()) {
                toChainCheckBox.setSelected(false);
            }
        });
        acceptRadioButton.addActionListener(e -> {
            if (acceptRadioButton.isSelected()) {
                logLevelCheckBox.setSelected(false);
                logPrefixCheckBox.setSelected(false);
                toChainCheckBox.setSelected(false);
            }
        });
        rejectRadioButton.addActionListener(e -> {
            if (rejectRadioButton.isSelected()) {
                logLevelCheckBox.setSelected(false);
                logPrefixCheckBox.setSelected(false);
                toChainCheckBox.setSelected(false);
            }
        });
        dropRadioButton.addActionListener(e -> {
            if (dropRadioButton.isSelected()) {
                logLevelCheckBox.setSelected(false);
                logPrefixCheckBox.setSelected(false);
                toChainCheckBox.setSelected(false);
            }
        });
        next.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(next)) {
                pcs.firePropertyChange("AddRule", 0, 1);
            }
        });
    }

    /**
     * Собрать данные, введенные пользователем.
     *
     * @return UserChoiceDataConsumer
     */
    @Override
    public UserChoiceDataConsumer gatherData() {
        this.model = VerdictCriteriaModel.Builder()
                .toChain((String) PanelUtill.getSelectedCriteriaComboBoxValue(toChainCheckBox, chain))
                .log_prefix(PanelUtill.getSelectedCriteriaFieldValue(logPrefixCheckBox, prefixField))
                .log_level((String) PanelUtill.getSelectedCriteriaComboBoxValue(logLevelCheckBox, logLevelCheck))
                .target(PanelUtill.getTargetFromRadioButtons(targetsList))
                .build();
        return this.model;
    }
}
