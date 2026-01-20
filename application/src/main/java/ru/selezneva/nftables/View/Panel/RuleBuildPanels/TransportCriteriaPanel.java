package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import com.google.common.collect.ImmutableList;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class TransportCriteriaPanel extends BasePanel {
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
    JComboBox<String> ICMPCodes = new JComboBox<>();


    JTextField sP = new JFormattedTextField(new MaskFormatter("####"));
    JTextField sdP = new JFormattedTextField(new MaskFormatter("######-#####"));
    JTextField dP = new JFormattedTextField(new MaskFormatter("#####"));
    JTextField ddP = new JFormattedTextField(new MaskFormatter("#####-#####"));
    JPanel flagsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
    JCheckBox msss = new JCheckBox("MSS");
    JComboBox<String> typeCombo = new JComboBox<>();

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
        gbc.gridy += 1;
        gbc.gridx = 0;
        gbc.gridwidth = 4;
        add(new JSeparator(), gbc);

        // Заголовок TCP/UDP
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Для TCP/UDP:"), gbc);

        // Порт источника
        gbc.gridx = 0;
        gbc.gridy += 1;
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
        gbc.gridy += 1;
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
        gbc.gridy += 1;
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

//        // Опции
//        gbc.gridwidth = 1;
//        gbc.gridx = 0;
//        gbc.gridy += 1;
//        gbc.fill = GridBagConstraints.NONE;
//        add(new JLabel("Опции:"), gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 1;
//        gbc.anchor = GridBagConstraints.WEST;
//        add(msss, gbc);

        // Заголовок ICMP
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.gridwidth = 1;
        add(new JLabel("Для ICMP:"), gbc);

        // Тип ICMP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(ICMPTypeCheckbox, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        ICMPTypes.setPreferredSize(new Dimension(150, 25));
        add(ICMPTypes, gbc);
        PanelUtill.initCheckBoxlistener(ICMPTypeCheckbox, Collections.singletonList(ICMPTypes));

//        // Код ICMP
//        gbc.gridwidth = 1;
//        gbc.gridx = 0;
//        gbc.gridy += 1;
//        gbc.anchor = GridBagConstraints.EAST;
//        add(ICMPСodeCheckbox, gbc);
//
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.WEST;
//        ICMPCodes.setPreferredSize(new Dimension(150, 25));
//        add(ICMPCodes, gbc);
//        PanelUtill.initCheckBoxlistener(ICMPСodeCheckbox,Collections.singletonList(ICMPCodes));

        setBorder(BorderFactory.createTitledBorder("Транспортные протоколы"));
    }

    private void initListeners() {
        PanelUtill.initRadioButtonlistener(tcpRdioButton, ImmutableList.of(sourcePortCheckbox, destPortCheckbox, flagsCheckbox,sourcePortRangeCheckbox,destPortRangeCheckbox));
        PanelUtill.initRadioButtonlistener(udpRdioButton, ImmutableList.of(sourcePortCheckbox, destPortCheckbox,sourcePortRangeCheckbox,destPortRangeCheckbox));
        PanelUtill.initRadioButtonlistener(icmpRdioButton, ImmutableList.of(ICMPTypeCheckbox));
    }


}
