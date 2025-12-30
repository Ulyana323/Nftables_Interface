package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;
import java.util.LinkedList;
import java.util.List;

public class TransportCriteriaPanel extends BasePanel {
    private String[] tcpFlags = {"syn", "ack", "rst", "psh", "ecn", "cwr"};
    private String[] protocols = {"tcp", "udp", "icmp"};
    List<JRadioButton> protocolCheck = new LinkedList<>();
    List<JCheckBox> flagsCheck = new LinkedList<>();
    JCheckBox ICMPType = new JCheckBox("Тип");
    JCheckBox ICMPСode = new JCheckBox("Код");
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
        for (String s : protocols) {
            protocolCheck.add(new JRadioButton(s));
        }
        for (int i = 0; i < protocols.length; i++) {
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
        add(new JLabel("Порт источника:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        sP.setColumns(6);
        add(sP, gbc);

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("Диапазон:"), gbc);

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        sdP.setColumns(12);
        add(sdP, gbc);

        // Порт назначения
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("Порт назначения:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        dP.setColumns(6);
        add(dP, gbc);

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel("Диапазон:"), gbc);

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.WEST;
        ddP.setColumns(12);
        add(ddP, gbc);

        // Флаги TCP
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.fill = GridBagConstraints.NONE;
        add(new JLabel("Для TCP пропускать флаги:"), gbc);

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

        // Опции
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.fill = GridBagConstraints.NONE;
        add(new JLabel("Опции:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(msss, gbc);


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
        add(ICMPType, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        ICMPTypes.setPreferredSize(new Dimension(150, 25));
        add(ICMPTypes, gbc);

        // Код ICMP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(ICMPСode, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        ICMPCodes.setPreferredSize(new Dimension(150, 25));
        add(ICMPCodes, gbc);

        setBorder(BorderFactory.createTitledBorder("Транспортные протоколы"));
    }


}
