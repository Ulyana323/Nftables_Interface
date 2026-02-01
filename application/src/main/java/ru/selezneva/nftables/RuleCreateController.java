package ru.selezneva.nftables;

import lombok.Getter;
import ru.selezneva.nftables.Controller.Operations.addRule.AddRuleOperation;
import ru.selezneva.nftables.Controller.Parsing.ChainsParser;
import ru.selezneva.nftables.Controller.Parsing.Parser;
import ru.selezneva.nftables.Model.IptableNode;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataSupplier;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.CommonCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.SpecialCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.TransportCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.VerdictCriteriaPanel;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.IOException;
import java.util.List;

public class RuleCreateController implements PropertyChangeListener {
    PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private CommonCriteriaPanel commonCriteriaPanel;
    private SpecialCriteriaPanel specialCriteriaPanel;
    private TransportCriteriaPanel transportCriteriaPanel;
    private VerdictCriteriaPanel verdictCriteriaPanel;

    @Getter
    private List<IptableNode> chains;
    private AddRuleOperation addRuleOperation;

    private RuleCreateController() {
    }

    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        pcs.addPropertyChangeListener(pcl);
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
        if (evt.getPropertyName().equals("commonCriteria")) {
            this.commonCriteriaPanel = (CommonCriteriaPanel) evt.getNewValue();
        }
        if (evt.getPropertyName().equals("specialCriteria")) {
            this.specialCriteriaPanel = (SpecialCriteriaPanel) evt.getNewValue();
        }
        if (evt.getPropertyName().equals("transportCriteria")) {
            this.transportCriteriaPanel = (TransportCriteriaPanel) evt.getNewValue();
        }
        if (evt.getPropertyName().equals("verdictCriteria")) {
            this.verdictCriteriaPanel = (VerdictCriteriaPanel) evt.getNewValue();
        }
        if (evt.getPropertyName().equals("AddRule")) {
            addRuleOperation.doOperation();
        }
        if (evt.getPropertyName().equals("newRuleAction")) {
            try {
                parseChain();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if (evt.getPropertyName().equals("CommonCriteriaInit")) {
            this.commonCriteriaPanel= (CommonCriteriaPanel) evt.getNewValue();
        }
        if (evt.getPropertyName().equals("TransportCriteriaInit")) {
            this.transportCriteriaPanel= (TransportCriteriaPanel) evt.getNewValue();
        }
        if (evt.getPropertyName().equals("allRulesCriteriaInit")) {
            initRuleOperation(commonCriteriaPanel,transportCriteriaPanel,specialCriteriaPanel,verdictCriteriaPanel);
        }
    }
    private void initRuleOperation(NewRuleDataSupplier ...newRuleDataSupplier) {
        addRuleOperation = new AddRuleOperation(newRuleDataSupplier);
    }

    public static class Holder {
        static final RuleCreateController ruleController = new RuleCreateController();

    }


}
