package ru.selezneva.nftables.View.Dialog;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class TableCreateDialog extends BaseDialog {
    private String[] families = {"ipv4", "ipv6", "arp", "inet", "bridge", "netdev"};
    JFormattedTextField tableName =  new JFormattedTextField("название");
    JButton yes= new JButton("Создать");
    JButton no= new JButton("Отмена");
    java.util.List<JRadioButton> choseFamily = new LinkedList<>();
    ButtonGroup familiesButtonsGroup = new ButtonGroup();


    {
        for (String f : families) {
            JRadioButton famButton = new JRadioButton(f);
            choseFamily.add(famButton);
            familiesButtonsGroup.add(famButton);
        }
    }
    public TableCreateDialog(JFrame owner) {
        super("Создание новой таблицы: ",owner);
        JPanel createTablePanel = new JPanel();
        createTablePanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        createTablePanel.add(new JLabel("Семейство протоколов:"), gbc);

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.WEST;
        for (JRadioButton jRadioButton : choseFamily) {
            createTablePanel.add(jRadioButton, gbc);
            gbc.gridy += 1;
        }

        gbc.gridx=0;
        gbc.gridy=8;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.5;
        gbc.gridwidth=2;
        createTablePanel.add(new JLabel("Название новой таблицы: "),gbc);
        gbc.gridx=2;
        gbc.gridwidth=2;
        createTablePanel.add(tableName,gbc);
        gbc.gridx=2;
        gbc.gridy=9;
        gbc.gridwidth=1;
        createTablePanel.add(no,gbc);
        gbc.gridx=3;
        gbc.gridwidth=1;
        createTablePanel.add(yes,gbc);
        no.addActionListener(e-> {
            if (e.getSource().equals(no)) {
                this.setVisible(false);
            }
        });
        getContentPane().add(createTablePanel);
        setSize(450, 360);
        setResizable(false);
    }

}
