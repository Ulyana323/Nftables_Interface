package ru.selezneva.iptables.View.Panel.ShowPanel;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JSplitPane;

import lombok.Getter;

import ru.selezneva.iptables.View.Design.enums.Colors;
import ru.selezneva.iptables.View.Panel.BasePanel;

/**
 * Главная панель с отображением правил.
 */
@Getter
public class ShowPanel extends BasePanel {

    private final RulesShowPanel rightShowPanel = new RulesShowPanel();

    private final LeftShowPanel leftShowPanel = new LeftShowPanel(this);

    /**
     * Конструктор.
     */
    public ShowPanel() {
        setLayout(new BorderLayout());

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                leftShowPanel,
                rightShowPanel
        );

        splitPane.setDividerLocation(220);
        splitPane.setOneTouchExpandable(true);
        add(splitPane, BorderLayout.CENTER);

        setSize(new Dimension(600, 600));

        setBackground(Colors.FIELD_FOR_INPUT.getColor());

    }

    /**
     * Обновить список правил.
     */
    public void updateRules() {
        rightShowPanel.updateTable();
    }
}
