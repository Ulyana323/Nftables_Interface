package ru.selezneva.nftables.View.Panel.ShowPanel;

import lombok.Getter;
import ru.selezneva.nftables.View.Design.enums.Colors;
import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import java.awt.*;

public class ShowPanel extends BasePanel {

    @Getter
    private RulesShowPanel rightShowPanel = new RulesShowPanel();

    @Getter
    private LeftShowPanel leftShowPanel = new LeftShowPanel(this);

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



    public void updateRules() {
        rightShowPanel.updateTable();
    }
}
