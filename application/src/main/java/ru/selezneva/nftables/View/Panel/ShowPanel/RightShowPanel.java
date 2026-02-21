package ru.selezneva.nftables.View.Panel.ShowPanel;

import ru.selezneva.nftables.Model.ChainListModel;
import ru.selezneva.nftables.Model.RuleListModel;
import ru.selezneva.nftables.View.Design.enums.Colors;

import javax.swing.*;
import java.awt.*;

public class RightShowPanel extends JPanel {
    JPanel rulesPanel;
    JTable rulesTable;

    public RightShowPanel() {
       initLayout();
    }

    private void initLayout(){
        createRulesPanel();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(rulesPanel);

        setBackground(Colors.FIELD_FOR_INPUT.getColor());
        setBorder(BorderFactory.createLoweredBevelBorder());
    }

    private void createRulesPanel() {
        rulesPanel = new JPanel(new BorderLayout());
        rulesTable = new JTable(new RuleListModel());
        rulesTable.setRowHeight(20);
        JScrollPane scrollPane = new JScrollPane(rulesTable);
        scrollPane.setPreferredSize(new Dimension(700, 300));
        rulesPanel.add(scrollPane, BorderLayout.CENTER);

    }
    public void updateTable(){
        rulesTable.clearSelection();

        rulesTable.setModel(new RuleListModel());
        rulesTable.repaint();
    }

}
