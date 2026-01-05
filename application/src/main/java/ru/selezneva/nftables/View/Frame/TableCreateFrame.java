package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.View.Panel.RuleBuildPanels.TableCriteriaPanel;

import javax.swing.*;
import java.awt.*;

public class TableCreateFrame extends BaseFrame{
    JFormattedTextField tableName =  new JFormattedTextField("название");
    JButton yes= new JButton("создать");
    JButton no= new JButton("отмена");
    public TableCreateFrame() {
        super("создание новой таблицы: ");
        JPanel createTablePanel = new JPanel();
        createTablePanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.5;
        gbc.gridwidth=2;
        createTablePanel.add(new JLabel("название новой таблицы"),gbc);
        gbc.gridx=2;
        gbc.gridwidth=2;
        createTablePanel.add(tableName,gbc);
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
