package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.Controller.MainController;
import ru.selezneva.nftables.Model.ChainListModel;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.ChainCriteriaModel;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Frame.Switcher;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeSupport;

public class СhainListDialog extends BaseDialog implements UserChoiceDataSupplier {
    public PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    private final Switcher frameSwitcher = Switcher.get();

    private final ChainListModel chainListModel = new ChainListModel();

    private ChainCriteriaModel model = ChainCriteriaModel.Builder().build();

    JButton delete = new JButton("Удалить");
    JButton exit = new JButton("Назад");
    JTextField selectedChain = new JTextField(15);
    JButton create = new JButton("Новая цепочка");

    private String selectedChainTable;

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
        rulesList.setModel(chainListModel);
        rulesList.getTableHeader().setReorderingAllowed(false);

        rulesList.getColumnModel().getColumn(0).setPreferredWidth(100); // Имя
        rulesList.getColumnModel().getColumn(1).setPreferredWidth(80);  // Т
        rulesList.getColumnModel().getColumn(2).setPreferredWidth(80);  // Политика
        rulesList.getColumnModel().getColumn(3).setPreferredWidth(80);  // Правил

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
        selectedChain.setEditable(false);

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
        north.add(selectedChain, gbc);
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
        pcs.addPropertyChangeListener(MainController.get());

        exit.addActionListener(e -> {
            if (e.getSource().equals(exit)) {
                this.setVisible(false);
            }
        });


        delete.addActionListener(e -> {
            if (e.getSource().equals(delete)) {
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
                    pcs.firePropertyChange("DelChain",0,this);

//                    ((DefaultTableModel) rulesList.getModel()).removeRow(rulesList.getSelectedRow());
//
//                    JOptionPane.showMessageDialog(
//                            this,
//                            "Цепочка '" + tableName + "' удалена",
//                            "Удаление",
//                            JOptionPane.INFORMATION_MESSAGE
//                    );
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
                selectedChain.setText(rulesList.getValueAt(row, 0).toString());
                selectedChainTable=rulesList.getValueAt(row, 1).toString();
            }
        });

        create.addActionListener(e -> {
            if (e.getSource().equals(create)) {
                frameSwitcher.switchIt("newChain");
            }
        });

    }
    @Override
    public UserChoiceDataConsumer gatherData() {
        model = ChainCriteriaModel.Builder()
                .chain(selectedChain.getText())
                .table(selectedChainTable)
                .build();
        return model;
    }
}
