package ru.selezneva.iptables.View.Panel;

import ru.selezneva.iptables.View.Panel.RuleBuildPanels.CommonCriteriaPanel;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.SpecialCriteriaPanel;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.TransportCriteriaPanel;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.VerdictCriteriaPanel;
import ru.selezneva.iptables.View.Panel.enums.PanelType;

import java.io.IOException;
import java.text.ParseException;

public class RuleBuilderPanelCreator extends PanelCreator {
    @Override
    public BasePanel createPanel(PanelType panelType) throws ParseException {
        BasePanel panel = null;
        switch (panelType) {
            case COMMON_BUILDER: {
                try {
                    panel = new CommonCriteriaPanel();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
                break;
            }
            case TRANSPORT_BUILDER:
                panel = new TransportCriteriaPanel();
                break;
            case VERDICT_BUILDER:
                try {
                    panel = new VerdictCriteriaPanel();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
                break;
            case SPECIAL_BUILDER:
                panel = new SpecialCriteriaPanel();
                break;
        }
        return panel;
    }

    private static class Holder {
        static final RuleBuilderPanelCreator I = new RuleBuilderPanelCreator();
    }

    public static RuleBuilderPanelCreator get() {
        return RuleBuilderPanelCreator.Holder.I;
    }
}
