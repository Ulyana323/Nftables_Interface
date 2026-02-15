package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.Controller.MainController;
import ru.selezneva.nftables.Model.ChainListModel;
import ru.selezneva.nftables.Model.criteria.ChainCriteriaModel;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Design.DesignComponentsFactory;
import ru.selezneva.nftables.View.Design.enums.ButtonTypes;
import ru.selezneva.nftables.View.Design.enums.Colors;
import ru.selezneva.nftables.View.Frame.Switcher;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeSupport;
import java.io.IOException;

public class СhainListDialog extends BaseDialog implements UserChoiceDataSupplier {
    public PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private final Switcher frameSwitcher = Switcher.get();
    private ChainCriteriaModel model = ChainCriteriaModel.Builder().build();

    JButton delete = DesignComponentsFactory.createDesignedButton("Удалить", ButtonTypes.DEFAULT);
    JButton exit = DesignComponentsFactory.createDesignedButton("Назад", ButtonTypes.EXIT);
    JTextField selectedChain = new JTextField(15);
    JButton create = DesignComponentsFactory.createDesignedButton("Новая цепочка", ButtonTypes.ENTER);

    private String selectedChainTable;

    JTable rulesList = new JTable();

    public СhainListDialog(JFrame owner) {
        super("управление цепочками", owner);
        setSize(600, 400);

        initLayout();
        initListeners();
    }

    private void initLayout(){
        getContentPane().add(createNorthPanel(), BorderLayout.NORTH);
        getContentPane().add(сreateCenterPanel(), BorderLayout.CENTER);
        getContentPane().add(сreateBottomPanel(), BorderLayout.SOUTH);
    }


    private JPanel сreateCenterPanel() {

        rulesList.setSelectionBackground(Color.GREEN);
        rulesList.setModel(new ChainListModel());
        rulesList.getTableHeader().setReorderingAllowed(false);

        rulesList.getColumnModel().getColumn(0).setPreferredWidth(100); // Имя
        rulesList.getColumnModel().getColumn(1).setPreferredWidth(80);  // Т
        rulesList.getColumnModel().getColumn(2).setPreferredWidth(80);  // Политика
        rulesList.getColumnModel().getColumn(3).setPreferredWidth(80);  // Правил

        JPanel center = new JPanel();
        center.setLayout(new BorderLayout());
        JScrollPane scroll = new JScrollPane(rulesList);
        center.add(scroll);
        center.setBorder(BorderFactory.createLoweredBevelBorder());

        return center;
    }

    private JPanel сreateBottomPanel() {
        JPanel bottom = new JPanel();
        bottom.setLayout(new GridBagLayout());
        JPanel panel= new JPanel();
        panel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        bottom.add(panel, new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.HORIZONTAL, new Insets(3, 0, 3, 3), 60, 0));
        bottom.add(create, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(3, 0, 3, 3), 0, 0));
        bottom.add(exit, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(3, 0, 3, 3), 0, 0));

        bottom.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        return bottom;
    }

    private JPanel createNorthPanel() {
        selectedChain.setEditable(false);

        JPanel north = new JPanel();
        north.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        JLabel label =  new JLabel("Цепочка: ");
        label.setBackground(Colors.FIELD_FOR_INPUT.getColor());

        JPanel panel= new JPanel();
        panel.add(label);
        panel.add(selectedChain);
        selectedChain.setBackground(Color.LIGHT_GRAY);
        selectedChain.setBorder(BorderFactory.createLoweredBevelBorder());

        panel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
       north.add(panel, new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(delete);
        buttonPanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        north.add(buttonPanel, new GridBagConstraints(3, 0, 1, 1, 0.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 0));

        north.setBackground(Colors.FIELD_FOR_INPUT.getColor());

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
                    pcs.firePropertyChange("DelChain", 0, this);

                    rulesList.clearSelection();
                    selectedChain.setText("");
                    selectedChainTable = "";

                    rulesList.setModel(new ChainListModel());
                    rulesList.repaint();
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
                if (row != -1) {
                    selectedChain.setText(rulesList.getValueAt(row, 0).toString());
                    selectedChainTable = rulesList.getValueAt(row, 1).toString();
                }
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
