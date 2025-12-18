package ru.selezneva.nftables.View;

import javax.swing.*;
import java.awt.*;

public class RightShowPanel extends JPanel {

    JPanel buttonPanel;
    JPanel rulesPanel;

    public RightShowPanel() {
        createButtonPanel();
        createRulesPanel();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(rulesPanel);
        add(buttonPanel);
    }

    private void createButtonPanel() {
        JPanel manage = new JPanel();
        JButton up = new JButton("вверх");
        JButton down = new JButton("вниз");
        manage.add(up);
        manage.add(down);
        manage.setAlignmentY(Component.BOTTOM_ALIGNMENT);

        buttonPanel = manage;

    }

    private void createRulesPanel() {
        JPanel toshow = new JPanel(new BorderLayout());
        JTextArea show = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(show);
        toshow.setAlignmentY(Component.TOP_ALIGNMENT);
        toshow.add(scrollPane, BorderLayout.CENTER);

        rulesPanel = toshow;

    }
}
