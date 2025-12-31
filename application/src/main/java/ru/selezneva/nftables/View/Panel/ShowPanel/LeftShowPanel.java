package ru.selezneva.nftables.View.Panel.ShowPanel;

import javax.swing.*;
import java.awt.*;

public class LeftShowPanel extends JPanel {
    JPanel choicePanel;
    JPanel statusPanel;

    private String[] families = {"ipv4", "ipv6", "arp", "inet", "bridge", "netdev"};
    private String[] tables = {"table1", "table2", "table3"};
    private String[] chains = {"chain1:base", "chain2:base", "chain3:regular"};
    private String[] hooks = {"prerouting", "input", "forward", "output", "postrouting"};

    public  LeftShowPanel() {
        createChoicePanel();
        createStatusPanel();
        setLayout(new BorderLayout());
        add(choicePanel, BorderLayout.NORTH);
        add(statusPanel, BorderLayout.SOUTH);
    }

    private void createChoicePanel() {
        JComboBox<String> fam = new JComboBox<>(families);
        JComboBox<String> ch = new JComboBox<>(chains);
        JComboBox<String> th = new JComboBox<>(tables);
        JComboBox<String> hk = new JComboBox<>(hooks);

        JPanel choice = new JPanel();
        GridLayout gridLayout = new GridLayout(4, 1, 20, 5);
        choice.setLayout(gridLayout);

        choice.add(fam);
        choice.add(th);
        choice.add(ch);
        choice.add(hk);

        choice.setAlignmentX(Component.LEFT_ALIGNMENT);
        choicePanel = choice;
    }

    private void createStatusPanel() {
        ButtonGroup status = new ButtonGroup();
        JRadioButton active = new JRadioButton("активна");
        JRadioButton nonactive = new JRadioButton("неактивна");
        status.add(active);
        status.add(nonactive);

        JPanel bottomLeft = new JPanel();
        GridLayout gridLayout = new GridLayout(2, 1, 5, 5);
        bottomLeft.setLayout(gridLayout);

        bottomLeft.add(active);
        bottomLeft.add(nonactive);

        statusPanel = bottomLeft;

    }
}
