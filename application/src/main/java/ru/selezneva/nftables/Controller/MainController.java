package ru.selezneva.nftables.Controller;

import lombok.Getter;
import ru.selezneva.nftables.Controller.Operations.chain.ChainOperation;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;
import ru.selezneva.nftables.Controller.Operations.rule.AddRuleOperation;
import ru.selezneva.nftables.Controller.Operations.rule.ListRuleOperation;
import ru.selezneva.nftables.Controller.Parsing.ChainsParser;
import ru.selezneva.nftables.Controller.Parsing.InterfacesParcer;
import ru.selezneva.nftables.Controller.Parsing.Parser;
import ru.selezneva.nftables.Model.IptableNode;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Dialog.ChainCreateDialog;
import ru.selezneva.nftables.View.Dialog.СhainListDialog;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.CommonCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.SpecialCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.TransportCriteriaPanel;
import ru.selezneva.nftables.View.Panel.RuleBuildPanels.VerdictCriteriaPanel;
import ru.selezneva.nftables.View.Panel.ShowPanel.ShowPanel;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Getter
public class MainController implements PropertyChangeListener {
    PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    private CommonCriteriaPanel commonCriteriaPanel;
    private SpecialCriteriaPanel specialCriteriaPanel;
    private TransportCriteriaPanel transportCriteriaPanel;
    private VerdictCriteriaPanel verdictCriteriaPanel;

    @Getter
    private List<IptableNode> chains;
    @Getter
    private List<IptableNode> filterChains;
    @Getter
    private List<IptableNode> natChains;
    @Getter
    private List<IptableNode> mangleChains;
    @Getter
    private List<IptableNode> currentChoiceChains;

    @Getter
    private List<IptableNode> interfaces;

    private AddRuleOperation addRuleOperation;
    private ChainOperation chainOperation;
    private ListRuleOperation listRuleOperation;

    private MainController() {
    }

    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        pcs.addPropertyChangeListener(pcl);
    }

    private void parseAllChains() throws IOException {
        Parser parseChains = new ChainsParser();
        this.chains = parseChains.parse();
    }

    public void initTableChains() throws IOException, ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Future<List<IptableNode>> filterFuture = executor.submit(() -> parseTableChain("filter"));
        Future<List<IptableNode>> mangleFuture = executor.submit(() -> parseTableChain("mangle"));
        Future<List<IptableNode>> natFuture = executor.submit(() -> parseTableChain("nat"));

        filterChains = filterFuture.get();
        mangleChains = mangleFuture.get();
        natChains = natFuture.get();

        executor.shutdown();
    }

    private List<IptableNode> parseTableChain(String table) throws IOException {
        Parser parseChains = new ChainsParser();
        return parseChains.parse(table);
    }

    private void parseTableChainRule(String table, String chain) throws IOException {
        Parser parseChains = new ChainsParser();
        this.currentChoiceChains = parseChains.parse(table, chain);
    }


    private void parseInterfaces() throws IOException {
        Parser parseInterfaces = new InterfacesParcer();
        this.interfaces = parseInterfaces.parse();
    }

    public static MainController get() {
        return Holder.controller;
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (evt.getPropertyName().equals("commonCriteria")) {
            this.commonCriteriaPanel = (CommonCriteriaPanel) evt.getNewValue();
            return;
        }
        if (evt.getPropertyName().equals("specialCriteria")) {
            this.specialCriteriaPanel = (SpecialCriteriaPanel) evt.getNewValue();
            return;
        }
        if (evt.getPropertyName().equals("transportCriteria")) {
            this.transportCriteriaPanel = (TransportCriteriaPanel) evt.getNewValue();
            return;
        }
        if (evt.getPropertyName().equals("verdictCriteria")) {
            this.verdictCriteriaPanel = (VerdictCriteriaPanel) evt.getNewValue();
            return;
        }
        if (evt.getPropertyName().equals("AddRule")) {
            initRuleOperation(commonCriteriaPanel, transportCriteriaPanel, specialCriteriaPanel, verdictCriteriaPanel);
            addRuleOperation.doOperation(OperationType.ADD_RULE);
            return;
        }
        if (evt.getPropertyName().equals("AddChain")) {
            chainOperation.doOperation(OperationType.ADD_CHAIN);
            return;
        }
        if (evt.getPropertyName().equals("DelChain")) {
            initChainOperation((СhainListDialog) evt.getNewValue());
            chainOperation.doOperation(OperationType.DELETE_CHAIN);
            return;
        }

        if (evt.getPropertyName().equals("parse")) {
            try {
                parseAllChains();
                parseInterfaces();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return;
        }
        if (evt.getPropertyName().equals("parseTableChains")) {
            try {
                initTableChains();
            } catch (IOException | ExecutionException | InterruptedException e) {
                throw new RuntimeException(e);
            }
            return;
        }
        if (evt.getPropertyName().equals("allRulesCriteriaInit")) {
            initRuleOperation(commonCriteriaPanel, transportCriteriaPanel, specialCriteriaPanel, verdictCriteriaPanel);
            return;
        }
        if (evt.getPropertyName().equals("allChainCriteriaInit")) {
            initChainOperation((ChainCreateDialog) evt.getNewValue());
            return;
        }
        if (evt.getPropertyName().equals("InitRules")) {
            try {
                parseAllChains();
                parseTableChainRule("filter", "INPUT");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return;
        }
        if (evt.getPropertyName().equals("updateRulesTable")) {
            try {
                parseTableChainRule(evt.getNewValue().toString(), "INPUT");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return;
        }
        if (evt.getPropertyName().equals("updateRulesChain")) {
            try {
                parseTableChainRule("filter", evt.getNewValue().toString());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return;
        }
        if (evt.getPropertyName().equals("DeleteRule")) {
            initRuleOperation();
            listRuleOperation.setRulesShowPanel(((ShowPanel) evt.getNewValue()).getRightShowPanel());
            listRuleOperation.doOperation(OperationType.DELETE_RULE);
            try {
                String chain = ((ShowPanel) evt.getNewValue()).getLeftShowPanel().getSelectedChain();
                String table = ((ShowPanel) evt.getNewValue()).getLeftShowPanel().getSelectedTable();
                parseTableChainRule(table, chain);
                ((ShowPanel) evt.getNewValue()).getRightShowPanel().updateTable();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return;
        }
    }

    private void initRuleOperation(UserChoiceDataSupplier... newRuleDataSupplier) {
        addRuleOperation = new AddRuleOperation(newRuleDataSupplier);
    }

    private void initChainOperation(UserChoiceDataSupplier newRuleDataSupplier) {
        chainOperation = new ChainOperation(newRuleDataSupplier);
    }

    private void initRuleOperation() {
        listRuleOperation = new ListRuleOperation();
    }

    public static class Holder {
        static final MainController controller = new MainController();

    }


}
