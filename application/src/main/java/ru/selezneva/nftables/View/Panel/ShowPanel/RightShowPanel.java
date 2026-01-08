package ru.selezneva.nftables.View.Panel.ShowPanel;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class RightShowPanel extends JPanel {
    JPanel rulesPanel;
    Object[] columns = new Object[]{"номер","цепочка","критерии","действия"};
    Object[][] data = {
            {1, "INPUT", "tcp dport 80", "ACCEPT"},
            {2, "INPUT", "tcp dport 22", "ACCEPT"},
            {3, "FORWARD", "ip saddr 192.168.1.0/24", "DROP"},
            {4, "OUTPUT", "udp dport 53", "ACCEPT"},
            {5, "PREROUTING", "tcp dport 443", "DNAT"}
    };
    JTable rulesTable;

    public RightShowPanel() {
        JLabel headerLabel = new JLabel("Список правил", SwingConstants.CENTER);

        createRulesPanel();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(headerLabel);
        add(rulesPanel);
    }


    private void createRulesPanel() {
        rulesPanel = new JPanel(new BorderLayout());
        rulesTable = new JTable(data, columns);
        rulesTable.setRowHeight(20);
        JScrollPane scrollPane = new JScrollPane(rulesTable);
        scrollPane.setPreferredSize(new Dimension(700, 300));
        rulesPanel.add(scrollPane, BorderLayout.CENTER);

    }

}
