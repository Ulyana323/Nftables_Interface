package ru.selezneva.nftables.View.Panel;

import ru.selezneva.nftables.View.Panel.RuleBuildPanels.*;

import java.text.ParseException;

public class RuleBuilderPanelCreator extends PanelCreator {
    @Override
    public BasePanel createPanel(PanelType panelType) throws ParseException {
        BasePanel panel = null;
        switch (panelType){
            case COMMON_BUILDER: panel = new CommonCriteriaPanel(); break;
            case TRANSPORT_BUILDER: panel = new TransportCriteriaPanel(); break;
            case VERDICT_BUILDER: panel = new VerdictCriteriaPanel(); break;
            case SPECIAL_BUILDER: panel = new SpecialCriteriaPanel(); break;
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
