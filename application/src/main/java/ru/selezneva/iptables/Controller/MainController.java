package ru.selezneva.iptables.Controller;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import java.io.IOException;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import com.google.common.base.Preconditions;
import lombok.Getter;
import lombok.Setter;

import ru.selezneva.iptables.Controller.Operations.chain.ChainOperation;
import ru.selezneva.iptables.Controller.Operations.enums.OperationType;
import ru.selezneva.iptables.Controller.Operations.rule.AddRuleOperation;
import ru.selezneva.iptables.Controller.Operations.rule.ListRuleOperation;
import ru.selezneva.iptables.Controller.Parsing.ChainsParser;
import ru.selezneva.iptables.Controller.Parsing.InterfacesParcer;
import ru.selezneva.iptables.Controller.Parsing.Parser;
import ru.selezneva.iptables.Model.IptableNode;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataSupplier;

import ru.selezneva.iptables.View.Dialog.ChainCreateDialog;
import ru.selezneva.iptables.View.Dialog.ChainListDialog;
import ru.selezneva.iptables.View.Frame.FrameSwitcher;
import ru.selezneva.iptables.View.Frame.MainFrame;
import ru.selezneva.iptables.View.Panel.PanelSwitcher;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.CommonCriteriaPanel;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.SpecialCriteriaPanel;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.TransportCriteriaPanel;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.VerdictCriteriaPanel;
import ru.selezneva.iptables.View.Panel.ShowPanel.LeftShowPanel;
import ru.selezneva.iptables.View.Panel.ShowPanel.RulesShowPanel;
import ru.selezneva.iptables.View.Panel.ShowPanel.ShowPanel;

/**
 * Класс Контроллер-медиатор для событий с главного окна графического интерфейса.
 */
@Getter
public final class MainController implements PropertyChangeListener, OperationController {

    private static MainController instance = new MainController();
    private static final int CHAIN_PARSE_STREAMS = 3;

    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    private CommonCriteriaPanel commonCriteriaPanel;
    private SpecialCriteriaPanel specialCriteriaPanel;
    private TransportCriteriaPanel transportCriteriaPanel;
    private VerdictCriteriaPanel verdictCriteriaPanel;
    private final FrameSwitcher frameswitcher = FrameSwitcher.get();
    private final PanelSwitcher panelSwitcher = PanelSwitcher.get();

    @Setter
    private MainFrame mainFrame;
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
    @Setter
    private ChainCreateDialog chainCreateDialog;

    @Getter
    private List<IptableNode> interfaces;

    private AddRuleOperation addRuleOperation;
    private ChainOperation chainOperation;
    private ListRuleOperation listRuleOperation;

    private MainController() {
    }

    /**
     * Получить singleton экземпляр.
     *
     * @return MainController instance
     */
    public static MainController get() {
        Preconditions.checkState(instance != null);
        return instance;
    }

    private void parseAllChains() throws IOException {
        Parser parseChains = new ChainsParser();
        this.chains = parseChains.parse();
    }

    /**
     * Загрузка существующих на данный момент цепочек.
     */
    public void initTableChains() throws IOException, ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(CHAIN_PARSE_STREAMS);

        Future<List<IptableNode>> filterFuture = executor.submit(() -> parseTableChain("filter"));
        Future<List<IptableNode>> mangleFuture = executor.submit(() -> parseTableChain("mangle"));
        Future<List<IptableNode>> natFuture = executor.submit(() -> parseTableChain("nat"));

        filterChains = filterFuture.get();
        mangleChains = mangleFuture.get();
        natChains = natFuture.get();

        executor.shutdown();
    }

    private List<IptableNode> parseTableChain(final String table) throws IOException {
        Parser parseChains = new ChainsParser();
        return parseChains.parse(table);
    }

    private void parseTableChainRule(final String table, final String chain) throws IOException {
        Parser parseChains = new ChainsParser();
        this.currentChoiceChains = parseChains.parse(table, chain);
    }

    private void parseInterfaces() throws IOException {
        Parser parseInterfaces = new InterfacesParcer();
        this.interfaces = parseInterfaces.parse();
    }

    /**
     * @param evt A PropertyChangeEvent object describing the event source
     *            and the property that has changed.
     */
    @Override
    public void propertyChange(final PropertyChangeEvent evt) {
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
            initChainOperation((ChainListDialog) evt.getNewValue());
            chainOperation.doOperation(OperationType.DELETE_CHAIN);
            return;
        }
        if (evt.getPropertyName().equals("updateRulesList")) {
            try {
                String chain = mainFrame.getShowPanel().getLeftShowPanel().getSelectedChain();
                String table = mainFrame.getShowPanel().getLeftShowPanel().getSelectedTable();
                parseTableChainRule(table, chain);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return;
        }
    }

    private void initRuleOperation(final UserChoiceDataSupplier... newRuleDataSupplier) {
        addRuleOperation = new AddRuleOperation(newRuleDataSupplier);
    }

    private void initChainOperation(final UserChoiceDataSupplier newRuleDataSupplier) {
        chainOperation = new ChainOperation(newRuleDataSupplier);
    }

    private void initRuleOperation() {
        listRuleOperation = new ListRuleOperation();
    }

    /**
     * Метод управляющий запросами пользователя на выполнение операций, представленных функциональными требованиями.
     *
     * @param operationType тип операции
     */
    @Override
    public void operationDoing(final OperationType operationType) {
        switch (operationType) {
            case ADD_RULE: {
                try {
                    parseAllChains();
                    parseInterfaces();
                    mainFrame.initRuleBuilder();
                    initRuleOperation(commonCriteriaPanel, transportCriteriaPanel, specialCriteriaPanel, verdictCriteriaPanel);
                    frameswitcher.switchIt("builder");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                break;
            }
            case ADD_CHAIN: {
                ChainCreateDialog chainCreateDialog = new ChainCreateDialog(mainFrame);
                mainFrame.setChainCreateDialog(chainCreateDialog);
                frameswitcher.addWhatToSwitch(chainCreateDialog, "newChain");
                initChainOperation(chainCreateDialog);
                frameswitcher.switchIt("newChain");
                break;
            }
            case DELETE_CHAIN: {
                break;
            }
            case DELETE_RULE: {
                RulesShowPanel rulesShowPanel = (mainFrame.getShowPanel()).getRightShowPanel();
                LeftShowPanel leftShowPanel = (mainFrame.getShowPanel()).getLeftShowPanel();
                initRuleOperation();
                listRuleOperation.setRulesShowPanel(rulesShowPanel);
                listRuleOperation.doOperation(OperationType.DELETE_RULE);
                try {
                    String chain = leftShowPanel.getSelectedChain();
                    String table = leftShowPanel.getSelectedTable();
                    parseTableChainRule(table, chain);
                    rulesShowPanel.updateTable();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                break;
            }
            case EDIT_CHAIN: {
                try {
                    initTableChains();
                    ChainListDialog chainListDialog = new ChainListDialog(mainFrame);
                    frameswitcher.addWhatToSwitch(chainListDialog, "chainList");
                    frameswitcher.switchIt("chainList");
                } catch (IOException | ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
                break;
            }
            case AUTH: {
                try {
                    mainFrame.getAuthFrame().setVisible(false);

                    parseAllChains();
                    parseTableChainRule("filter", "INPUT");

                    mainFrame.setShowPanel(new ShowPanel());

                    panelSwitcher.addWhatToSwitch(mainFrame.getShowPanel(), "show");
                    mainFrame.pack();
                    mainFrame.setVisible(true);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                break;
            }

            default: {
                break;
            }
        }
    }

}
