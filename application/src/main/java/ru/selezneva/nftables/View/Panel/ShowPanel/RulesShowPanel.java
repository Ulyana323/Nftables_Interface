package ru.selezneva.nftables.View.Panel.ShowPanel;

import lombok.Getter;
import ru.selezneva.nftables.View.model.RuleListModel;
import ru.selezneva.nftables.View.Design.DesignUtill;
import ru.selezneva.nftables.View.Design.enums.Colors;

import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.util.Vector;

public class RulesShowPanel extends JPanel {
    JPanel rulesPanel;
    JTable rulesTable;

    @Getter
    private String selectedRuleNum;
    @Getter
    private String selectedRuleChain;

    public RulesShowPanel() {
        initLayout();
        initListeners();
    }

    private void initLayout() {
        createRulesPanel();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(rulesPanel);

        setBackground(Colors.FIELD_FOR_INPUT.getColor());
        setBorder(BorderFactory.createLoweredBevelBorder());

    }

    private void createRulesPanel() {
        rulesPanel = new JPanel(new BorderLayout());
        RuleListModel ruleListModel=new RuleListModel();
        rulesTable = new JTable(ruleListModel);

        JScrollPane scrollPane = new JScrollPane(rulesTable);
        scrollPane.setPreferredSize(new Dimension(800, 300));
        rulesPanel.add(scrollPane, BorderLayout.CENTER);

        DesignUtill.setDefaultTable(rulesTable);
        rulesTable.setEditingColumn(JTable.AUTO_RESIZE_OFF);
        setColumnsSizes();
    }

    public void updateTable() {
        rulesTable.clearSelection();
        rulesTable.setModel(new RuleListModel());
        setColumnsSizes();
        rulesTable.repaint();
    }

    private void setColumnsSizes(){
        rulesTable.getColumnModel().getColumn(0).setMaxWidth(65);
        rulesTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        rulesTable.getColumnModel().getColumn(2).setPreferredWidth(200);
        rulesTable.getColumnModel().getColumn(3).setPreferredWidth(600);
        rulesTable.getColumnModel().getColumn(4).setPreferredWidth(205);
    }

    private void initListeners() {
        rulesTable.getSelectionModel().addListSelectionListener(e -> {
            int row = rulesTable.getSelectedRow();
            if (row != -1) {
                selectedRuleNum = rulesTable.getValueAt(row, 0).toString();
                selectedRuleChain = rulesTable.getValueAt(row, 2).toString();
            }
        });

    }

}
