package ru.selezneva.nftables;

import ru.selezneva.nftables.Controller.Parsing.ChainsParser;
import ru.selezneva.nftables.Controller.Parsing.Parser;
import ru.selezneva.nftables.Model.IptableNode;
import ru.selezneva.nftables.Model.criteria.CommonCriteriaModel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.*;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.util.List;

public class RuleCreateController implements PropertyChangeListener {
    private CommonCriteriaPanel commonCriteriaPanel;
    private SpecialCriteriaPanel specialCriteriaPanel;
    private TransportCriteriaPanel transportCriteriaPanel;
    private VerdictCriteriaPanel verdictCriteriaPanel;
    private List<IptableNode> chains;

    private RuleCreateController() {

    }
    private void parseChain() throws IOException {
        Parser parseChains = new ChainsParser();
        this.chains = parseChains.parse();
    }
    public static RuleCreateController get() {
        return Holder.ruleController;
    }
    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if(evt.getPropertyName().equals("newRuleAction")){
            try {
                parseChain();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if(evt.getPropertyName().equals("commonCriteria")){
            this.commonCriteriaPanel= (CommonCriteriaPanel) evt.getNewValue();
        }
        if(evt.getPropertyName().equals("specialCriteria")){
            this.specialCriteriaPanel= (SpecialCriteriaPanel) evt.getNewValue();
        }
        if(evt.getPropertyName().equals("transportCriteria")){
            this.transportCriteriaPanel= (TransportCriteriaPanel) evt.getNewValue();
        }
        if(evt.getPropertyName().equals("verdictCriteria")){
            this.verdictCriteriaPanel= (VerdictCriteriaPanel) evt.getNewValue();
        }
    }





    public static class Holder {
        static final RuleCreateController ruleController = new RuleCreateController();

    }


}
