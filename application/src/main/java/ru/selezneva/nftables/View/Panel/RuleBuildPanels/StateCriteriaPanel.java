package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.List;

public class StateCriteriaPanel extends BasePanel {
    JPanel directionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
    ButtonGroup bg = new ButtonGroup();
    JRadioButton s = new JRadioButton("Исходное");
    JRadioButton d = new JRadioButton("Ответное");
    List<JCheckBox> stateCheck = new LinkedList<>();
    List<JCheckBox> directionCheck = new LinkedList<>();

    JTextField TTL = new JTextField(10);
    JCheckBox state = new JCheckBox("Состояние:");
    JCheckBox direction = new JCheckBox("Направление:");
    JCheckBox time = new JCheckBox("Время жизни:");
    private String[] states = {" Установленное (established)", "Новое (new)", "Cвязанное (related)", "Неккоректное (invalid)"};

    public StateCriteriaPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.ipady = 0;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;

        // Состояние
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        add(state, gbc);


        // Чекбоксы состояний (размещаем справа от заголовка)
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;

        // Создаем панель для состояний
        JPanel statesPanel = new JPanel();
        statesPanel.setLayout(new BoxLayout(statesPanel, BoxLayout.Y_AXIS));
        for (String stateName : states) {
            JCheckBox cb = new JCheckBox(stateName);
            stateCheck.add(cb);
            Component add = statesPanel.add(cb);
            state.addItemListener(e -> {
                boolean enabled = state.isSelected();
                cb.setEnabled(enabled);
                if (!enabled) cb.setSelected(false);
            });
            cb.setEnabled(state.isSelected());
        }
        add(statesPanel, gbc);

        gbc.gridy += 1;
        gbc.gridwidth = 4;
        gbc.gridx = 0;
        add(new JSeparator(), gbc);


        // Направление
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy += 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(direction, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;

        bg.add(s);
        bg.add(d);
        direction.addItemListener(e -> {
            boolean enabled = direction.isSelected();
            s.setEnabled(enabled);
            d.setEnabled(enabled);
            if (!enabled) {
                s.setSelected(false);
                d.setSelected(false);
            }
        });
        s.setEnabled(direction.isSelected());
        d.setEnabled(direction.isSelected());
        directionPanel.add(s);
        directionPanel.add(d);
        add(directionPanel, gbc);

        gbc.gridy += 1;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.VERTICAL;
        add(time, gbc);
        gbc.gridx = 1;
        add(TTL, gbc);

        time.addItemListener(e -> {
            TTL.setEnabled(time.isSelected());
        });
        TTL.setEnabled(time.isSelected());


        setBorder(BorderFactory.createTitledBorder("Состояние (contrack)"));
    }
}
