package ru.selezneva.iptables.View.Panel.ShowPanel;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import lombok.Getter;

import ru.selezneva.iptables.View.model.RuleListModel;
import ru.selezneva.iptables.View.Design.DesignUtill;
import ru.selezneva.iptables.View.Design.enums.Colors;

/**
 * Панель с таблицей правил.
 */
public class RulesShowPanel extends JPanel {
    private JPanel rulesPanel;
    private JTable rulesTable;

    @Getter
    private String selectedRuleNum;
    @Getter
    private String selectedRuleChain;

    /**
     * .
     */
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
        RuleListModel ruleListModel = new RuleListModel();
        rulesTable = new JTable(ruleListModel);

        JScrollPane scrollPane = new JScrollPane(rulesTable);
        scrollPane.setPreferredSize(new Dimension(800, 300));
        rulesPanel.add(scrollPane, BorderLayout.CENTER);

        DesignUtill.setDefaultTable(rulesTable);
        rulesTable.setEditingColumn(JTable.AUTO_RESIZE_OFF);
        setColumnsSizes();
    }

    /**
     * Обновить таблиц с правилами.
     */
    public void updateTable() {
        rulesTable.clearSelection();
        rulesTable.setModel(new RuleListModel());
        setColumnsSizes();
        rulesTable.repaint();
    }

    private void setColumnsSizes() {
        rulesTable.getColumnModel().getColumn(0).setMinWidth(65);
        rulesTable.getColumnModel().getColumn(1).setMinWidth(100);
        rulesTable.getColumnModel().getColumn(2).setMinWidth(150);
        rulesTable.getColumnModel().getColumn(3).setMinWidth(400);
        rulesTable.getColumnModel().getColumn(4).setMinWidth(150);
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
