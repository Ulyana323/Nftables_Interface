package ru.selezneva.nftables.View.Panel.ShowPanel;

import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import java.awt.*;

public class ShowPanel extends BasePanel {
    RightShowPanel rightShowPanel = new RightShowPanel();
    LeftShowPanel leftShowPanel = new LeftShowPanel();

    public ShowPanel() {
        setLayout(new BorderLayout());

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                leftShowPanel,
                rightShowPanel
        );
        splitPane.setDividerLocation(100); // Начальная позиция разделителя
        splitPane.setOneTouchExpandable(true); // Кнопки для быстрого расширения

        add(splitPane, BorderLayout.CENTER);
    }
}
