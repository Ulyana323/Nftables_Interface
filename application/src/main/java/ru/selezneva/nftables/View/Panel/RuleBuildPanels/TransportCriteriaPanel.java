package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import com.google.common.collect.ImmutableList;
import lombok.Getter;
import ru.selezneva.nftables.Model.criteria.TransportCriteriaModel;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Design.DesignUtill;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class TransportCriteriaPanel extends BasePanel implements UserChoiceDataSupplier {
    @Getter
    private TransportCriteriaModel model = TransportCriteriaModel.Builder().build();
    private String[] tcpFlags = {"syn", "ack", "rst", "psh", "ecn", "cwr"};
    private String[] icmpTypes = {"any", "echo-reply", "redirect", "echo-request", "parameter-problem"
            , "destination-unreachable","source-quench","router-advertisement","timestamp-request","timestamp-reply"};

    JRadioButton tcpRdioButton = new JRadioButton("tcp");
    JRadioButton udpRdioButton = new JRadioButton("udp");
    JRadioButton icmpRdioButton = new JRadioButton("icmp");
    List<JRadioButton> protocolCheck = new LinkedList<>();
    List<JCheckBox> flagsCheck = new LinkedList<>();
    JCheckBox ICMPTypeCheckbox = new JCheckBox("Тип");
    JCheckBox sourcePortCheckbox = new JCheckBox("Порт источника:");
    JCheckBox sourcePortRangeCheckbox = new JCheckBox("Диапазон:");
    JCheckBox destPortCheckbox = new JCheckBox("Порт назначения:");
    JCheckBox destPortRangeCheckbox = new JCheckBox("Диапазон:");
    JCheckBox flagsCheckbox = new JCheckBox("Для TCP пропускать флаги:");
    JComboBox<String> ICMPTypes = new JComboBox<>(icmpTypes);
    JSpinner sP = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    JSpinner sourceStartRangePort = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    JSpinner sourceEndRangePort = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    JSpinner dP = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    JSpinner destStartRangePort = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    JSpinner destEndRangePort = new JSpinner(new SpinnerNumberModel(0, 0, 65535, 1));
    JPanel flagsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

    public TransportCriteriaPanel() {
        super();
        initView();
        initListeners();
    }

    private void initView() {
        DesignUtill.setDefaultInputDesign(ICMPTypes,sourceEndRangePort.getEditor(),sourceStartRangePort.getEditor(),sP.getEditor(),dP.getEditor(),
                destStartRangePort,destEndRangePort);

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;
        ButtonGroup bg= new ButtonGroup();
        bg.add(tcpRdioButton);
        bg.add(udpRdioButton);
        bg.add(icmpRdioButton);


        // Протокол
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

        // Заголовок TCP/UDP
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Для TCP/UDP:"), gbc);

        // Порт источника
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(sourcePortCheckbox, gbc);
        sourcePortCheckbox.setBackground(this.getBackground());

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(sP, gbc);
        PanelUtill.initCheckBoxlistener(sourcePortCheckbox, Collections.singletonList(sP));

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(sourcePortRangeCheckbox, gbc);
        sourcePortRangeCheckbox.setBackground(this.getBackground());

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        add(sourceStartRangePort, gbc);
        PanelUtill.initCheckBoxlistener(sourcePortRangeCheckbox, Collections.singletonList(sourceStartRangePort));

        gbc.gridx = 4;
        gbc.anchor = GridBagConstraints.WEST;
        add(new JLabel("-"), gbc);
        gbc.gridx = 5;
        gbc.anchor = GridBagConstraints.WEST;
        add(sourceEndRangePort, gbc);
        PanelUtill.initCheckBoxlistener(sourcePortRangeCheckbox, Collections.singletonList(sourceEndRangePort));
        sourcePortRangeCheckbox.setBackground(this.getBackground());

        // Порт назначения
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.EAST;
        add(destPortCheckbox, gbc);
        destPortCheckbox.setBackground(this.getBackground());

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(dP, gbc);
        PanelUtill.initCheckBoxlistener(destPortCheckbox, Collections.singletonList(dP));

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(destPortRangeCheckbox, gbc);
        destPortRangeCheckbox.setBackground(this.getBackground());
        destPortRangeCheckbox.setBackground(this.getBackground());

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        add(destStartRangePort, gbc);
        PanelUtill.initCheckBoxlistener(destPortRangeCheckbox, Collections.singletonList(destStartRangePort));


        gbc.gridx = 4;
        gbc.anchor = GridBagConstraints.WEST;
        add(new JLabel("-"), gbc);

        gbc.gridx = 5;
        gbc.anchor = GridBagConstraints.WEST;
        add(destEndRangePort, gbc);
        PanelUtill.initCheckBoxlistener(destPortRangeCheckbox, Collections.singletonList(destEndRangePort));

        // Флаги TCP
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
        PanelUtill.initCheckBoxlistener(flagsCheckbox, flagsCheck);

        // Заголовок ICMP
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 1;
        add(new JLabel("Для ICMP:"), gbc);

        // Тип ICMP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.anchor = GridBagConstraints.EAST;
        add(ICMPTypeCheckbox, gbc);
        ICMPTypeCheckbox.setBackground(this.getBackground());

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        ICMPTypes.setPreferredSize(new Dimension(150, 25));
        add(ICMPTypes, gbc);
        PanelUtill.initCheckBoxlistener(ICMPTypeCheckbox, Collections.singletonList(ICMPTypes));


        setBorder(BorderFactory.createLoweredBevelBorder());
    }

    private void initListeners() {
        PanelUtill.initRadioButtonlistener(tcpRdioButton, ImmutableList.of(sourcePortCheckbox, destPortCheckbox, flagsCheckbox, sourcePortRangeCheckbox, destPortRangeCheckbox));
        PanelUtill.initRadioButtonlistener(udpRdioButton, ImmutableList.of(sourcePortCheckbox, destPortCheckbox, sourcePortRangeCheckbox, destPortRangeCheckbox));
        PanelUtill.initRadioButtonlistener(icmpRdioButton, ImmutableList.of(ICMPTypeCheckbox));
    }

    @Override
    public UserChoiceDataConsumer gatherData() {
        this.model = TransportCriteriaModel.Builder()
                .transportProtocols(model.parseProtocol(protocolCheck))
                .sourcePort(PanelUtill.getSelectedCriteriaNumberFromSpinner(sourcePortCheckbox, sP))
                .destPort(PanelUtill.getSelectedCriteriaNumberFromSpinner(destPortCheckbox, dP))
                .flagsTCP(PanelUtill.getSelectedTCPFlagsFromListCheckBox(flagsCheckbox,flagsCheck))
                .sourceRangePort(PanelUtill.getSelectedCriteriaRangePort(sourcePortRangeCheckbox,sourceStartRangePort,sourceEndRangePort))
                .icmpType((String) PanelUtill.getSelectedCriteriaComboBoxValue(ICMPTypeCheckbox,ICMPTypes))
                .destRangePort(PanelUtill.getSelectedCriteriaRangePort(destPortRangeCheckbox,destStartRangePort,destEndRangePort)).build();
        return this.model;
    }

}
