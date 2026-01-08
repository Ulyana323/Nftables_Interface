package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.View.Frame.Switcher;

import javax.swing.*;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class СhainListDialog extends BaseDialog {

    private final Switcher frameSwitcher = Switcher.get();

    private String[] headers = new String[]{"Имя", "Тип", "Хук", "Приоритет", "Политика", "Правил"};
    JButton delete = new JButton("Удалить");
    JButton exit = new JButton("Назад");
    JTextField selectedTable = new JTextField(15);
    JButton create = new JButton("Новая цепочка");

    private Object[][] rowData = {
            {"input", "filter", "input", 0, "accept", 5},
            {"output", "filter", "output", 0, "accept", 3},
            {"forward", "filter", "forward", 0, "drop", 2},
            {"prerouting", "nat", "prerouting", -100, "accept", 4},
            {"postrouting", "nat", "postrouting", 100, "accept", 3},
            {"local_in", "route", "input", 0, "accept", 1},
            {"local_out", "route", "output", 0, "accept", 2},
            {"wan_in", "filter", "input", 10, "drop", 15},
            {"wan_out", "filter", "output", 10, "accept", 8},
            {"dmz", "filter", "forward", 20, "accept", 6}
    };
    JTable rulesList = new JTable();

    public СhainListDialog(JFrame owner) {
        super("управление цепочками", owner);
        setSize(600, 400);

        getContentPane().add(createNorthPanel(), BorderLayout.NORTH);
        getContentPane().add(сreateCenterPanel(), BorderLayout.CENTER);
        getContentPane().add(сreateBottomPanel(), BorderLayout.SOUTH);
        initListeners();
    }

    private JPanel сreateCenterPanel() {

        rulesList.setSelectionBackground(Color.GREEN);
        rulesList.setModel(new TableListModel(rowData, headers));
        rulesList.getTableHeader().setReorderingAllowed(false);

        rulesList.getColumnModel().getColumn(0).setPreferredWidth(100); // Имя
        rulesList.getColumnModel().getColumn(1).setPreferredWidth(80);  // Тип
        rulesList.getColumnModel().getColumn(2).setPreferredWidth(80);  // Хук
        rulesList.getColumnModel().getColumn(3).setPreferredWidth(80);  // Приоритет
        rulesList.getColumnModel().getColumn(4).setPreferredWidth(80);  // Политика
        rulesList.getColumnModel().getColumn(5).setPreferredWidth(80);  // Правил

        JPanel center = new JPanel();
        center.setLayout(new BorderLayout());
        JScrollPane scroll = new JScrollPane(rulesList);
        center.add(scroll);

        return center;
    }

    private JPanel сreateBottomPanel() {
        JPanel bottom = new JPanel();
        bottom.add(create);
        bottom.add(exit);

        return bottom;
    }

    private JPanel createNorthPanel() {
        selectedTable.setEditable(false);

        JPanel north = new JPanel();
        north.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(10, 5, 5, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        north.add(new JLabel("Цепочка: "), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        north.add(selectedTable, gbc);
        gbc.gridx = 3;
        gbc.gridwidth = 5;
        gbc.weightx = 1.0;
        north.add(new JPanel(), gbc);
        gbc.gridx = 8;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        north.add(delete, gbc);

        return north;
    }

    private void initListeners() {
        exit.addActionListener(e -> {
            if (e.getSource().equals(exit)) {
                this.setVisible(false);
            }
        });

        delete.addActionListener(e->{
            if(e.getSource().equals(delete))
            {
               // int modelRow = rulesList.convertRowIndexToModel(rulesList.getSelectedRow());
                String tableName = (String) rulesList.getModel().getValueAt(rulesList.getSelectedRow(), 0);

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Вы уверены, что хотите удалить цепочку '" + tableName + "'?",
                        "Подтверждение удаления",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    ((DefaultTableModel)rulesList.getModel()).removeRow(rulesList.getSelectedRow());

                    JOptionPane.showMessageDialog(
                            this,
                            "Цепочка '" + tableName + "' удалена",
                            "Удаление",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Пожалуйста, выберите строку для удаления",
                        "Ошибка",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        });

        rulesList.getSelectionModel().addListSelectionListener((e) -> {
            if (!e.getValueIsAdjusting()) {
                int row = rulesList.getSelectedRow();
                selectedTable.setText(rulesList.getValueAt(row, 0).toString());
            }
        });

        create.addActionListener(e->{
            if(e.getSource().equals(create))
            {
                frameSwitcher.switchIt("newChain");
            }
        });

    }
    private static class TableListModel extends DefaultTableModel {

        public TableListModel(Object[][] rowData, String[] headers) {
            super(rowData,headers);
        }

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    }
}
