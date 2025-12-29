package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;

public class TransportCriteriaPanel extends BasePanel {
    private String[] tcpFlags = {"syn", "ack", "rst", "psh", "ecn", "cwr"};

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

        int row = 0;

        // Заголовок TCP/UDP
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Для TCP/UDP:"), gbc);
        row++;

        // Порт источника
        gbc.gridx = 0;
        gbc.gridy = row;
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
        row++;

        // Порт назначения
        gbc.gridx = 0;
        gbc.gridy = row;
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
        row++;

        // Флаги TCP
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.NORTHEAST;
        gbc.fill = GridBagConstraints.NONE;
        add(new JLabel("Для TCP пропускать флаги:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        for (String flag : tcpFlags) {
            flagsPanel.add(new JCheckBox(flag));
        }
        add(flagsPanel, gbc);
        row++;

        // Опции
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        add(new JLabel("Опции:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        add(msss, gbc);
        row++;

        // Заголовок ICMP
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Для ICMP"), gbc);
        row++;

        // Тип ICMP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("Тип"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        typeCombo.setPreferredSize(new Dimension(150, 25));
        add(typeCombo, gbc);
        row++;

        // Код ICMP
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JCheckBox("Код"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        JComboBox<String> codeCombo = new JComboBox<>();
        codeCombo.setPreferredSize(new Dimension(150, 25));
        add(codeCombo, gbc);

        setBorder(BorderFactory.createTitledBorder("Транспортные протоколы"));
    }


}
