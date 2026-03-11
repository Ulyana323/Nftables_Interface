package ru.selezneva.iptables.View.Panel.RuleBuildPanels;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import com.google.common.collect.ImmutableList;

import lombok.Getter;

import ru.selezneva.iptables.Model.criteria.TransportCriteriaModel;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.iptables.View.Design.DesignUtill;
import ru.selezneva.iptables.View.Panel.BasePanel;
import ru.selezneva.iptables.View.utill.PanelUtill;

/**
 * Панель для ввода значений для параметров транспортных протоколов при создании правила.
 */
public class TransportCriteriaPanel extends BasePanel implements UserChoiceDataSupplier {
    private final String[] tcpFlags = {"syn", "ack", "rst", "psh", "ecn", "cwr"};
    private final String[] icmpTypes = {"any", "echo-reply",
            "redirect", "echo-request", "parameter-problem", "destination-unreachable",
            "source-quench", "router-advertisement", "timestamp-request", "timestamp-reply"};
    private final JRadioButton tcpRdioButton = new JRadioButton("tcp");
    private final JRadioButton udpRdioButton = new JRadioButton("udp");
    private final JRadioButton icmpRdioButton = new JRadioButton("icmp");
    private final List<JRadioButton> protocolCheck = new LinkedList<>();
    private final List<JCheckBox> flagsCheck = new LinkedList<>();
    private final JCheckBox icmpTypeCheckbox = new JCheckBox("Тип");
    private final JCheckBox sourcePortCheckbox = new JCheckBox("Порт источника:");
    private final JCheckBox sourcePortRangeCheckbox = new JCheckBox("Диапазон:");
    private final JCheckBox destPortCheckbox = new JCheckBox("Порт назначения:");
    private final JCheckBox destPortRangeCheckbox = new JCheckBox("Диапазон:");
    private final JCheckBox flagsCheckbox = new JCheckBox("Для TCP пропускать флаги:");
    private final JSpinner sP = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    private final JSpinner sourceStartRangePort = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    private final JSpinner sourceEndRangePort = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    private final JSpinner dP = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    private final JSpinner destStartRangePort = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    private final JSpinner destEndRangePort = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    private final JPanel flagsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
    private final JComboBox<String> icmpType = new JComboBox<>(icmpTypes);

    @Getter
    private TransportCriteriaModel model = TransportCriteriaModel.builder().build();

    /**
     * .
     */
    public TransportCriteriaPanel() {
        super();
        initView();
        initListeners();
    }

    private void initView() {
        DesignUtill.setDefaultInputDesign(icmpType, sourceEndRangePort.getEditor(),
                sourceStartRangePort.getEditor(), sP.getEditor(), dP.getEditor(),
                destStartRangePort, destEndRangePort);

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;
        ButtonGroup bg = new ButtonGroup();
        bg.add(tcpRdioButton);
        bg.add(udpRdioButton);
        bg.add(icmpRdioButton);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Протокол:"), gbc);

        protocolCheck.add(tcpRdioButton);
        protocolCheck.add(udpRdioButton);
        protocolCheck.add(icmpRdioButton);

        for (int i = 0; i < 3; i++) {
            gbc.gridwidth = 1;
            gbc.gridx = i + 1;
            protocolCheck.get(i).setBackground(this.getBackground());
            add(protocolCheck.get(i), gbc);
        }
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 6;
        add(new JSeparator(), gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Для TCP/UDP:"), gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(sourcePortCheckbox, gbc);
        sourcePortCheckbox.setBackground(this.getBackground());

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(sP, gbc);
        PanelUtill.initCheckBoxListener(sourcePortCheckbox, Collections.singletonList(sP));

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(sourcePortRangeCheckbox, gbc);
        sourcePortRangeCheckbox.setBackground(this.getBackground());

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        add(sourceStartRangePort, gbc);
        PanelUtill.initCheckBoxListener(sourcePortRangeCheckbox, Collections.singletonList(sourceStartRangePort));

        gbc.gridx = 4;
        gbc.anchor = GridBagConstraints.WEST;
        add(new JLabel("-"), gbc);
        gbc.gridx = 5;
        gbc.anchor = GridBagConstraints.WEST;
        add(sourceEndRangePort, gbc);
        PanelUtill.initCheckBoxListener(sourcePortRangeCheckbox, Collections.singletonList(sourceEndRangePort));
        sourcePortRangeCheckbox.setBackground(this.getBackground());

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.EAST;
        add(destPortCheckbox, gbc);
        destPortCheckbox.setBackground(this.getBackground());

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(dP, gbc);
        PanelUtill.initCheckBoxListener(destPortCheckbox, Collections.singletonList(dP));

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(destPortRangeCheckbox, gbc);
        destPortRangeCheckbox.setBackground(this.getBackground());
        destPortRangeCheckbox.setBackground(this.getBackground());

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        add(destStartRangePort, gbc);
        PanelUtill.initCheckBoxListener(destPortRangeCheckbox, Collections.singletonList(destStartRangePort));

        gbc.gridx = 4;
        gbc.anchor = GridBagConstraints.WEST;
        add(new JLabel("-"), gbc);

        gbc.gridx = 5;
        gbc.anchor = GridBagConstraints.WEST;
        add(destEndRangePort, gbc);
        PanelUtill.initCheckBoxListener(destPortRangeCheckbox, Collections.singletonList(destEndRangePort));

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.fill = GridBagConstraints.NONE;
        add(flagsCheckbox, gbc);
        flagsCheckbox.setBackground(this.getBackground());

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        for (String flag : tcpFlags) {
            JCheckBox j = new JCheckBox(flag);
            j.setBackground(this.getBackground());
            flagsCheck.add(j);
            flagsPanel.add(j);
        }
        add(flagsPanel, gbc);
        flagsPanel.setBackground(this.getBackground());
        PanelUtill.initCheckBoxListener(flagsCheckbox, flagsCheck);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 1;
        add(new JLabel("Для ICMP:"), gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.anchor = GridBagConstraints.EAST;
        add(icmpTypeCheckbox, gbc);
        icmpTypeCheckbox.setBackground(this.getBackground());

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        icmpType.setPreferredSize(new Dimension(150, 25));
        add(icmpType, gbc);
        PanelUtill.initCheckBoxListener(icmpTypeCheckbox, Collections.singletonList(icmpType));


        setBorder(BorderFactory.createLoweredBevelBorder());
    }

    private void initListeners() {
        PanelUtill.initRadioButtonlistener(tcpRdioButton, ImmutableList.of(sourcePortCheckbox, destPortCheckbox,
                flagsCheckbox, sourcePortRangeCheckbox, destPortRangeCheckbox));
        PanelUtill.initRadioButtonlistener(udpRdioButton, ImmutableList.of(sourcePortCheckbox, destPortCheckbox,
                sourcePortRangeCheckbox, destPortRangeCheckbox));
        PanelUtill.initRadioButtonlistener(icmpRdioButton, ImmutableList.of(icmpTypeCheckbox));
    }

    /**
     * Cобрать данные, введенные пользователем.
     *
     * @return UserChoiceDataConsumer
     */
    @Override
    public UserChoiceDataConsumer gatherData() {
        this.model = TransportCriteriaModel.builder()
                .transportProtocols(model.parseProtocol(protocolCheck))
                .sourcePort(PanelUtill.getSelectedCriteriaNumberFromSpinner(sourcePortCheckbox, sP))
                .destPort(PanelUtill.getSelectedCriteriaNumberFromSpinner(destPortCheckbox, dP))
                .flagsTCP(PanelUtill.getSelectedTCPFlagsFromListCheckBox(flagsCheckbox, flagsCheck))
                .sourceRangePort(PanelUtill.getSelectedCriteriaRangePort(sourcePortRangeCheckbox, sourceStartRangePort, sourceEndRangePort))
                .icmpType((String) PanelUtill.getSelectedCriteriaComboBoxValue(icmpTypeCheckbox, icmpType))
                .destRangePort(PanelUtill.getSelectedCriteriaRangePort(destPortRangeCheckbox, destStartRangePort, destEndRangePort)).build();
        return this.model;
    }

}
