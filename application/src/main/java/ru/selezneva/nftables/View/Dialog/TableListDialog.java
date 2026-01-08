package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.View.Frame.Switcher;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TableListDialog extends  BaseDialog {
    private final Switcher frameSwitcher = Switcher.get();

    private String[] headers = new String[]{"Имя", "Семейство", "Хук", "Цепочек"};
    JButton delete = new JButton("Удалить");
    JButton exit = new JButton("Назад");
    JTextField selectedTable = new JTextField(15);
    JButton create = new JButton("Новая таблица");

    private Object[][] rowData = {
            {"input", "filter", "input",  5},
            {"output", "filter", "output", 3},
            {"forward", "filter", "forward",  2},
            {"prerouting", "nat", "prerouting",  4},
            {"postrouting", "nat", "postrouting",  3},
            {"local_in", "route", "input",   1},
            {"local_out", "route", "output",  2},
            {"wan_in", "filter", "input", 15},
            {"wan_out", "filter", "output", 8},
            {"dmz", "filter", "forward", 6}
    };
    JTable rulesList = new JTable();

    public TableListDialog(JFrame owner) {
        super("Управление таблицами", owner);
        setSize(600, 400);

        getContentPane().add(createNorthPanel(), BorderLayout.NORTH);
        getContentPane().add(сreateCenterPanel(), BorderLayout.CENTER);
        getContentPane().add(сreateBottomPanel(), BorderLayout.SOUTH);
        initListeners();
    }

    private JPanel сreateCenterPanel() {

        rulesList.setSelectionBackground(Color.GREEN);
        rulesList.setModel(new TableListDialog.TableListModel(rowData, headers));
        rulesList.getTableHeader().setReorderingAllowed(false);

        rulesList.getColumnModel().getColumn(0).setPreferredWidth(100);
        rulesList.getColumnModel().getColumn(1).setPreferredWidth(80);
        rulesList.getColumnModel().getColumn(2).setPreferredWidth(80);
        rulesList.getColumnModel().getColumn(3).setPreferredWidth(80);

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
        north.add(new JLabel("Таблица:"), gbc);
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
                        "Вы уверены, что хотите удалить таблицу '" + tableName + "'?",
                        "Подтверждение удаления",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    ((DefaultTableModel)rulesList.getModel()).removeRow(rulesList.getSelectedRow());

                    JOptionPane.showMessageDialog(
                            this,
                            "Таблица '" + tableName + "' удалена",
                            "Удаление",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Пожалуйста, выберите таблицу для удаления",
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
                frameSwitcher.switchIt("newTable");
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
