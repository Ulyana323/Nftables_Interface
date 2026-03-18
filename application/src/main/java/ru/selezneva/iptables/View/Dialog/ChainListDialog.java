package ru.selezneva.iptables.View.Dialog;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import java.beans.PropertyChangeSupport;

import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.View.model.ChainListModel;
import ru.selezneva.iptables.Model.criteria.ChainCriteriaModel;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.iptables.View.Design.DesignComponentsFactory;
import ru.selezneva.iptables.View.Design.DesignUtill;
import ru.selezneva.iptables.View.Design.enums.ButtonTypes;
import ru.selezneva.iptables.View.Design.enums.Colors;
import ru.selezneva.iptables.View.Frame.FrameSwitcher;

/**
 * Диалог с выводом всех цепочек
 */
public class ChainListDialog extends BaseDialog implements UserChoiceDataSupplier {
    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private final FrameSwitcher frameSwitcher = FrameSwitcher.get();
    private ChainCriteriaModel model = ChainCriteriaModel.builder().build();

    private JButton delete = DesignComponentsFactory.createDesignedButton("Удалить", ButtonTypes.DEFAULT);
    private JButton exit = DesignComponentsFactory.createDesignedButton("Назад", ButtonTypes.EXIT);
    private JTextField selectedChain = new JTextField(15);
    private JButton create = DesignComponentsFactory.createDesignedButton("Новая цепочка", ButtonTypes.ENTER);

    private String selectedChainTable;

    private JTable chainList = new JTable();

    /**
     * Конструктор
     *
     * @param owner окно
     */
    public ChainListDialog(final JFrame owner) {
        super("управление цепочками", owner);
        setSize(600, 400);

        initLayout();
        initListeners();
    }

    private void initLayout() {
        getContentPane().add(createNorthPanel(), BorderLayout.NORTH);
        getContentPane().add(createCenterPanel(), BorderLayout.CENTER);
        getContentPane().add(createBottomPanel(), BorderLayout.SOUTH);
    }


    private JPanel createCenterPanel() {

        chainList.setModel(new ChainListModel());
        DesignUtill.setDefaultTable(chainList);

        chainList.getColumnModel().getColumn(0).setPreferredWidth(100);
        chainList.getColumnModel().getColumn(1).setPreferredWidth(80);
        chainList.getColumnModel().getColumn(2).setPreferredWidth(80);
        chainList.getColumnModel().getColumn(3).setPreferredWidth(80);

        JPanel center = new JPanel();
        center.setLayout(new BorderLayout());
        JScrollPane scroll = new JScrollPane(chainList);
        center.add(scroll);
        center.setBorder(BorderFactory.createLoweredBevelBorder());

        return center;
    }

    private JPanel createBottomPanel() {
        JPanel bottom = new JPanel();
        bottom.setLayout(new GridBagLayout());
        JPanel panel = new JPanel();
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
        JLabel label = new JLabel("Цепочка: ");
        label.setBackground(Colors.FIELD_FOR_INPUT.getColor());

        JPanel panel = new JPanel();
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
                String tableName = (String) chainList.getModel().getValueAt(chainList.getSelectedRow(), 0);

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Вы уверены, что хотите удалить цепочку '" + tableName + "'?",
                        "Подтверждение удаления",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    pcs.firePropertyChange("DelChain", 0, this);

                    chainList.clearSelection();
                    selectedChain.setText("");
                    selectedChainTable = "";

                    chainList.setModel(new ChainListModel());
                    chainList.repaint();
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

        chainList.getSelectionModel().addListSelectionListener((e) -> {
            if (!e.getValueIsAdjusting()) {
                int row = chainList.getSelectedRow();
                if (row != -1) {
                    selectedChain.setText(chainList.getValueAt(row, 0).toString());
                    selectedChainTable = chainList.getValueAt(row, 1).toString();
                }
            }
        });

        create.addActionListener(e -> {
            if (e.getSource().equals(create)) {
                frameSwitcher.switchIt("newChain");
            }
        });

    }

    /**
     * Собрать введеные данные
     *
     * @return UserChoiceDataConsumer
     */
    @Override
    public UserChoiceDataConsumer gatherData() {
        model = ChainCriteriaModel.builder()
                .chain(selectedChain.getText())
                .table(selectedChainTable)
                .build();
        return model;
    }
}
