package ru.selezneva.nftables.View.Dialog;

import javax.swing.*;
import java.awt.*;

public class ChainCreateDialog extends BaseDialog {
    JFormattedTextField tableName =  new JFormattedTextField("название");
    JButton yes= new JButton("создать");
    JButton no= new JButton("отмена");
    JRadioButton base= new JRadioButton("базовая");
    JRadioButton custom= new JRadioButton("пользовательская");
    public ChainCreateDialog(JFrame owner) {
        super("создание новой цепочки: ",owner);
        setResizable(false);
        JPanel createTablePanel = new JPanel();
        createTablePanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.5;
        gbc.gridwidth=2;
        createTablePanel.add(new JLabel("название новой цепочки"),gbc);
        gbc.gridx=2;
        gbc.gridwidth=2;
        createTablePanel.add(tableName,gbc);
        gbc.gridx=0;
        gbc.gridy=1;
        gbc.gridwidth=2;
        createTablePanel.add(new JLabel("тип цепочки"),gbc);

        ButtonGroup buttonGroup= new ButtonGroup();
        buttonGroup.add(base);
        buttonGroup.add(custom);

        gbc.gridx=2;
        gbc.gridy=1;
        gbc.gridwidth=1;
        createTablePanel.add(base,gbc);
        gbc.gridx=3;
        createTablePanel.add(custom,gbc);
        gbc.gridx=2;
        gbc.gridy=2;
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
        setSize(450, 130);
        setResizable(false);
    }
}
