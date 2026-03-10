package ru.selezneva.nftables.View.Dialog;

import lombok.Getter;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.Panel.PanelCreator;
import ru.selezneva.nftables.View.Panel.enums.PanelType;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.CommonCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.SpecialCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.TransportCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.VerdictCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuilderPanelCreator;

import javax.swing.*;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

@Getter
public class RuleBuilderDialog extends BaseDialog {
    JTabbedPane sections = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
    PanelCreator ruleBuilderPanel = RuleBuilderPanelCreator.get();

    List<BasePanel> lst = new ArrayList<>();
    private final CommonCriteriaPanel commonCriteriaPanel;
    private final SpecialCriteriaPanel specialCriteriaPanel;
    private final TransportCriteriaPanel transportCriteriaPanel;
    private final VerdictCriteriaPanel verdictCriteriaPanel;

    String[] labels = new String[]{"общие критерии", "транспортные протоколы", "специальные", "вердикт"};

    public RuleBuilderDialog(JFrame owner) throws ParseException {
        super("Конструктор правил", owner);

        for (int i = 0; i < labels.length; i++) {
            JPanel panel = ruleBuilderPanel.createPanel(PanelType.values()[i]);
            sections.addTab(labels[i], panel);
            lst.add((BasePanel) panel);
        }
        this.commonCriteriaPanel = (CommonCriteriaPanel) lst.get(0);
        this.transportCriteriaPanel = (TransportCriteriaPanel) lst.get(1);
        this.specialCriteriaPanel = (SpecialCriteriaPanel) lst.get(2);
        this.verdictCriteriaPanel = (VerdictCriteriaPanel) lst.get(3);

        getContentPane().add(sections);
        setSize(600, 400);
        setResizable(false);
        pack();
    }
}
