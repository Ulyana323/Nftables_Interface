package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.View.Panel.PanelCreator;
import ru.selezneva.nftables.View.Panel.PanelType;
import ru.selezneva.nftables.View.Panel.RuleBuilderPanelCreator;

import javax.swing.*;
import java.text.ParseException;

public class RuleBuilderFrame extends BaseFrame {
    JTabbedPane sections = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
    PanelCreator ruleBuilderPanel = RuleBuilderPanelCreator.get();

    String[] labels = new String[]{"таблица", "сетевой уровень", "транспортный уровень", "канальный уровень", "состояние", "вердикт"};

    public RuleBuilderFrame() throws ParseException {
        super("Конструктор правил");

        for (int i = 0; i < labels.length; i++) {
            sections.addTab(labels[i], ruleBuilderPanel.createPanel(PanelType.values()[i]));
        }
        getContentPane().add(sections);
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 400);
    }
}
