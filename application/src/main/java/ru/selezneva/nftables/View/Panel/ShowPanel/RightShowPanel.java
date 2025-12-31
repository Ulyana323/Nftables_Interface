package ru.selezneva.nftables.View.Panel.ShowPanel;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class RightShowPanel extends JPanel {

    JPanel buttonPanel;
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

        createButtonPanel();
        createRulesPanel();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(headerLabel);
        add(rulesPanel);
        add(buttonPanel);
    }

    private void createButtonPanel() {
        JPanel manage = new JPanel();
        JButton up = new JButton("вверх");
        JButton down = new JButton("вниз");
        manage.add(up);
        manage.add(down);
        manage.setAlignmentY(Component.BOTTOM_ALIGNMENT);

        buttonPanel = manage;

    }

    private void createRulesPanel() {
        rulesPanel = new JPanel(new BorderLayout());
        rulesTable = new JTable(data, columns);
        JScrollPane scrollPane = new JScrollPane(rulesTable);
        scrollPane.setPreferredSize(new Dimension(500, 300));
        rulesPanel.add(scrollPane, BorderLayout.CENTER);

    }

}
