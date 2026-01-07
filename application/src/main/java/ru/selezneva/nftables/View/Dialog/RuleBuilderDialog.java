package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.View.Panel.PanelCreator;
import ru.selezneva.nftables.View.Panel.PanelType;
import ru.selezneva.nftables.View.Panel.RuleBuilderPanelCreator;

import javax.swing.*;
import java.text.ParseException;

public class RuleBuilderDialog extends BaseDialog {
    JTabbedPane sections = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
    PanelCreator ruleBuilderPanel = RuleBuilderPanelCreator.get();

    String[] labels = new String[]{"таблица", "сетевой уровень", "транспортный уровень", "канальный уровень", "состояние", "вердикт"};

    public RuleBuilderDialog(JFrame owner) throws ParseException {
        super("Конструктор правил",owner);

        for (int i = 0; i < labels.length; i++) {
            sections.addTab(labels[i], ruleBuilderPanel.createPanel(PanelType.values()[i]));
        }
        getContentPane().add(sections);
        setSize(600, 400);
        setResizable(false);
    }
}
