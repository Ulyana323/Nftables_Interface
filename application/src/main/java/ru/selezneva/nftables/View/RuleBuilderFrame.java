package ru.selezneva.nftables.View;

import ru.selezneva.nftables.View.Panel.PanelCreator;
import ru.selezneva.nftables.View.Panel.PanelType;
import ru.selezneva.nftables.View.Panel.RuleBuilderPanelCreator;

import javax.swing.*;
import java.text.ParseException;

public class RuleBuilderFrame extends JFrame {
    JTabbedPane sections = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
    PanelCreator ruleBuilderPanel = RuleBuilderPanelCreator.get();

    String[] labels = new String[]{"таблица", "сетевой уровень", "транспортный уровень", "канальный уровень", "состояние", "вердикт"};

    public RuleBuilderFrame() throws ParseException {

//        sections.addTab("таблица", ruleBuilderPanel.createTablePanel());
//        sections.addTab("сетевой уровень", ruleBuilderPanel.createNetCriteriaPanel());
//        sections.addTab("транспортный уровень", ruleBuilderPanel.createTransportCriteriaPanel());
//        sections.addTab("канальный уровень", ruleBuilderPanel.createChanneCriteriaPanel());
//        sections.addTab("состояние", ruleBuilderPanel.createStatePanel());
//        sections.addTab("вердикт", ruleBuilderPanel.createVerdictPanel());
        for (int i = 0; i < labels.length; i++) {
            sections.addTab(labels[i], ruleBuilderPanel.createPanel(PanelType.values()[i]));
        }
        getContentPane().add(sections);
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 600);
        setVisible(true);
    }
}
