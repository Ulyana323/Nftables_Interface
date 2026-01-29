package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import com.google.common.collect.ImmutableList;
import ru.selezneva.nftables.Model.criteria.TransportCriteriaModel;
import ru.selezneva.nftables.Model.criteria.newRuleDataConsumer;
import ru.selezneva.nftables.Model.criteria.newRuleDataSupplier;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class TransportCriteriaPanel extends BasePanel implements newRuleDataSupplier {
    private TransportCriteriaModel model;
    private String[] tcpFlags = {"syn", "ack", "rst", "psh", "ecn", "cwr"};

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
    JComboBox<String> ICMPTypes = new JComboBox<>();


    JTextField sP = new JFormattedTextField(new MaskFormatter("####"));
    JTextField sdP = new JFormattedTextField(new MaskFormatter("######-#####"));
    JTextField dP = new JFormattedTextField(new MaskFormatter("#####"));
    JTextField ddP = new JFormattedTextField(new MaskFormatter("#####-#####"));
    JPanel flagsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

    public TransportCriteriaPanel() throws ParseException {
        initView();
        initListeners();
    }

    private void initView() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;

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
            add(protocolCheck.get(i), gbc);
        }
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 4;
        add(new JSeparator(), gbc);

        // Заголовок TCP/UDP
        gbc.gridx = 0;
        gbc.gridy =2;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Для TCP/UDP:"), gbc);

        // Порт источника
        gbc.gridx = 0;
        gbc.gridy =3;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(sourcePortCheckbox, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        sP.setColumns(6);
        add(sP, gbc);
        PanelUtill.initCheckBoxlistener(sourcePortCheckbox, Collections.singletonList(sP));

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(sourcePortRangeCheckbox, gbc);

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        sdP.setColumns(12);
        add(sdP, gbc);
        PanelUtill.initCheckBoxlistener(sourcePortRangeCheckbox, Collections.singletonList(sdP));

        // Порт назначения
        gbc.gridx = 0;
        gbc.gridy =4;
        gbc.anchor = GridBagConstraints.EAST;
        add(destPortCheckbox, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        dP.setColumns(6);
        add(dP, gbc);
        PanelUtill.initCheckBoxlistener(destPortCheckbox, Collections.singletonList(dP));

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(destPortRangeCheckbox, gbc);

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        ddP.setColumns(12);
        add(ddP, gbc);
        PanelUtill.initCheckBoxlistener(destPortRangeCheckbox, Collections.singletonList(ddP));

        // Флаги TCP
        gbc.gridx = 0;
        gbc.gridy =5;
        gbc.fill = GridBagConstraints.NONE;
        add(flagsCheckbox, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        for (String flag : tcpFlags) {
            JCheckBox j = new JCheckBox(flag);
            flagsCheck.add(j);
            flagsPanel.add(j);
        }
        add(flagsPanel, gbc);
        PanelUtill.initCheckBoxlistener(flagsCheckbox, flagsCheck);

        // Заголовок ICMP
        gbc.gridx = 0;
        gbc.gridy =6;
        gbc.gridwidth = 1;
        add(new JLabel("Для ICMP:"), gbc);

        // Тип ICMP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy =7;
        gbc.anchor = GridBagConstraints.EAST;
        add(ICMPTypeCheckbox, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        ICMPTypes.setPreferredSize(new Dimension(150, 25));
        add(ICMPTypes, gbc);
        PanelUtill.initCheckBoxlistener(ICMPTypeCheckbox, Collections.singletonList(ICMPTypes));

        setBorder(BorderFactory.createTitledBorder("Транспортные протоколы"));
    }

    private void initListeners() {
        PanelUtill.initRadioButtonlistener(tcpRdioButton, ImmutableList.of(sourcePortCheckbox, destPortCheckbox, flagsCheckbox,sourcePortRangeCheckbox,destPortRangeCheckbox));
        PanelUtill.initRadioButtonlistener(udpRdioButton, ImmutableList.of(sourcePortCheckbox, destPortCheckbox,sourcePortRangeCheckbox,destPortRangeCheckbox));
        PanelUtill.initRadioButtonlistener(icmpRdioButton, ImmutableList.of(ICMPTypeCheckbox));
    }

    private void gatherValues()
    {
     this.model= TransportCriteriaModel.builder()
             .protocols(model.parseProtocol(protocolCheck))
             .sourcePort(PanelUtill.getSelectedCriteriaFieldValue(sourcePortCheckbox,sP))
             .destPort(PanelUtill.getSelectedCriteriaFieldValue(destPortCheckbox,dP))
             .sourceRangeFromPort(PanelUtill.parseRangeFrom(sdP.getText()))
             .sourceRangeToPort(PanelUtill.parseRangeTo(sdP.getText()))
             .destRangeFromPort(PanelUtill.parseRangeTo(ddP.getText()))
             .destRangeToPort(PanelUtill.parseRangeTo(ddP.getText()))
             .build();
    }


    @Override
    public newRuleDataConsumer gatherDataOfNewRule() {
        this.model= TransportCriteriaModel.builder()
                .protocols(model.parseProtocol(protocolCheck))
                .sourcePort(PanelUtill.getSelectedCriteriaFieldValue(sourcePortCheckbox,sP))
                .destPort(PanelUtill.getSelectedCriteriaFieldValue(destPortCheckbox,dP))
                .sourceRangeFromPort(PanelUtill.parseRangeFrom(sdP.getText()))
                .sourceRangeToPort(PanelUtill.parseRangeTo(sdP.getText()))
                .destRangeFromPort(PanelUtill.parseRangeTo(ddP.getText()))
                .destRangeToPort(PanelUtill.parseRangeTo(ddP.getText()))
                .build();
        return this.model;
    }
}
