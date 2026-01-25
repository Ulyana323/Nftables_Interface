package ru.selezneva.nftables.View.Dialog;

import lombok.Getter;
import ru.selezneva.nftables.View.Panel.PanelCreator;
import ru.selezneva.nftables.View.Panel.PanelType;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.CommonCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.SpecialCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.TransportCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.VerdictCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuilderPanelCreator;

import javax.swing.*;
import java.text.ParseException;

@Getter
public class RuleBuilderDialog extends BaseDialog {
    JTabbedPane sections = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
    PanelCreator ruleBuilderPanel = RuleBuilderPanelCreator.get();
    private final CommonCriteriaPanel commonCriteriaPanel;
    private final SpecialCriteriaPanel specialCriteriaPanel;
    private final TransportCriteriaPanel transportCriteriaPanel;
    private final VerdictCriteriaPanel verdictCriteriaPanel;

    String[] labels = new String[]{"общие критерии", "транспортные протоколы", "специальные", "вердикт"};

    public RuleBuilderDialog(JFrame owner) throws ParseException {
        super("Конструктор правил",owner);

        for (int i = 0; i < labels.length; i++) {
            sections.addTab(labels[i], ruleBuilderPanel.createPanel(PanelType.values()[i]));
        }
        this.commonCriteriaPanel=(CommonCriteriaPanel) sections.getTabComponentAt(0);
        this.specialCriteriaPanel=(SpecialCriteriaPanel) sections.getTabComponentAt(1);
        this.transportCriteriaPanel=(TransportCriteriaPanel) sections.getTabComponentAt(2);
        this.verdictCriteriaPanel=(VerdictCriteriaPanel) sections.getTabComponentAt(3);

        getContentPane().add(sections);
        setSize(600, 400);
        setResizable(false);
        pack();
    }
}
