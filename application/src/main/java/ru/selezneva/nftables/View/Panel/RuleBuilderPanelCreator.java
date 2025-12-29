package ru.selezneva.nftables.View.Panel;

import ru.selezneva.nftables.View.Panel.RuleBuildPanels.*;

import javax.swing.*;
import java.text.ParseException;

public class RuleBuilderPanelCreator extends PanelCreator {
    @Override
    public BasePanel createPanel(PanelType panelType) throws ParseException {
        BasePanel panel = null;
        switch (panelType){
            case NET_BUILDER: panel = new NetCriteriaPanel(); break;
            case TRANSPORT_BUILDER: panel = new TransportCriteriaPanel(); break;
            case STATE_BUILDER: panel = new StateCriteriaPanel(); break;
            case VERDICT_BUILDER: panel = new VerdictCriteriaPanel(); break;
            case TABLE_BUILDER: panel = new TableCriteriaPanel(); break;
            case CHANNEL_BUILDER: panel = new ChannelCriteriaPanel(); break;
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
