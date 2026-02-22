package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.Controller.Auth.AuthorizeStatus;
import ru.selezneva.nftables.Controller.MainController;
import ru.selezneva.nftables.Model.Root;
import ru.selezneva.nftables.View.Design.DesignUtill;
import ru.selezneva.nftables.View.Design.enums.Colors;
import ru.selezneva.nftables.View.Dialog.ChainCreateDialog;
import ru.selezneva.nftables.View.Dialog.ExpertModeDialog;
import ru.selezneva.nftables.View.Dialog.RuleBuilderDialog;
import ru.selezneva.nftables.View.Dialog.СhainListDialog;
import ru.selezneva.nftables.View.Panel.PanelSwitcher;
import ru.selezneva.nftables.View.Panel.ShowPanel.ShowPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.text.ParseException;

public class MainFrame extends BaseFrame implements PropertyChangeListener {

    PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private final PanelSwitcher panelSwitcher = PanelSwitcher.get();
    private final Switcher frameSwitcher = Switcher.get();

    private final MainController controller = MainController.get();

    JPanel showPanel;
    RuleBuilderDialog buildRulesDialog;
    JFrame authFrame;
    JDialog chainCreateDialog;
    JDialog expertModeDialog;
    JDialog chainListDialog;
    JFrame monitoringFrame;

    public static MainFrame get() {
        return Holder.mainFrame;
    }

    public static void start() {
        Holder.mainFrame.frameSwitcher.switchIt("auth");
    }

    public static class Holder {
        static final MainFrame mainFrame;

        static {
            try {
                mainFrame = new MainFrame();
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private MainFrame() throws ParseException {
        super("Iptables GUI");

        setLayout(new BorderLayout());
        expertModeDialog = new ExpertModeDialog(this);
        authFrame = new AuthorizationFrame();
        monitoringFrame = new MonitoringFrame();

        frameSwitcher.addWhatToSwitch(authFrame, "auth");
        frameSwitcher.addWhatToSwitch(expertModeDialog, "expert");
        frameSwitcher.addWhatToSwitch(monitoringFrame, "monitor");

        add(panelSwitcher, BorderLayout.CENTER);

        initListeners();
        setSize(new Dimension(700, 300));
        setVisible(false);
        pack();
        setJMenuBar(createUpMenu());
        setLocationRelativeTo(null);
        setBackground(Colors.FIELD_FOR_INPUT.getColor());
    }

    private void initRuleBuilder() {
        try {
            buildRulesDialog = new RuleBuilderDialog(this);
            frameSwitcher.addWhatToSwitch(buildRulesDialog, "builder");
            pcs.firePropertyChange("commonCriteria", null, buildRulesDialog.getCommonCriteriaPanel());
            pcs.firePropertyChange("specialCriteria", null, buildRulesDialog.getSpecialCriteriaPanel());
            pcs.firePropertyChange("transportCriteria", null, buildRulesDialog.getTransportCriteriaPanel());
            pcs.firePropertyChange("verdictCriteria", null, buildRulesDialog.getVerdictCriteriaPanel());

        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }

    private JMenuBar createUpMenu() {
        JMenuBar jMenu = new JMenuBar();

        JMenuItem addRule = new JMenuItem("Создать");
        addRule.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(addRule)) {
                pcs.firePropertyChange("parse", 0, 1);
                initRuleBuilder();
                pcs.firePropertyChange("allRulesCriteriaInit", 0, buildRulesDialog.getTransportCriteriaPanel());
                frameSwitcher.switchIt("builder");
            }
        });
        JMenuItem deleteRule = new JMenuItem("Удалить выбранное");
        deleteRule.addActionListener((ActionEvent e) -> {
            pcs.firePropertyChange("DeleteRule", 0, showPanel);
        });
        JMenuItem addTable = new JMenuItem("Создать");
        addTable.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(addTable)) {
                frameSwitcher.switchIt("newTable");
            }
        });
        JMenuItem addChain = new JMenuItem("Создать");
        addChain.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(addChain)) {
                chainCreateDialog = new ChainCreateDialog(this);
                frameSwitcher.addWhatToSwitch(chainCreateDialog, "newChain");
                pcs.firePropertyChange("allChainCriteriaInit", 0, chainCreateDialog);
                frameSwitcher.switchIt("newChain");
            }
        });

        JMenuItem openExpert = new JMenuItem("Открыть");
        openExpert.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(openExpert)) {
                frameSwitcher.switchIt("expert");
            }
        });
        JMenuItem openMonitor = new JMenuItem("Открыть");
        openMonitor.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(openMonitor)) {
                frameSwitcher.switchIt("monitor");
            }
        });
        JMenuItem editChain = new JMenuItem("Редактировать");
        editChain.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(editChain)) {
                pcs.firePropertyChange("parseTableChains", 0, 1);
                chainListDialog = new СhainListDialog(this);
                frameSwitcher.addWhatToSwitch(chainListDialog, "chainList");
                frameSwitcher.switchIt("chainList");
            }
        });
        JMenu rules = new JMenu("Правила");
        JMenu chains = new JMenu("Цепочки");
        JMenu expert = new JMenu("Эксперт");
        //   JMenu config = new JMenu("Настройки");
        JMenu help = new JMenu("Помощь");

        jMenu.add(rules);
        jMenu.add(chains);
        jMenu.add(expert);
        // jMenu.add(config);
        jMenu.add(help);

        rules.add(addRule);
        rules.add(deleteRule);

        chains.add(addChain);
        chains.add(editChain);

        expert.add(openExpert);
        help.add(openMonitor);

        jMenu.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        DesignUtill.setDefaultJMenu(rules, chains, expert, help);


        return jMenu;
    }

    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        pcs.addPropertyChangeListener(pcl);
    }

    public void removePropertyChangeListener(PropertyChangeListener pcl) {
        pcs.removePropertyChangeListener(pcl);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (evt.getPropertyName().equals("auth")) {
            if (evt.getNewValue().equals(AuthorizeStatus.AUTHORIZED)) {
                authFrame.setVisible(false);
                pcs.firePropertyChange("InitRules", 0, showPanel);
                showPanel = new ShowPanel();
                panelSwitcher.addWhatToSwitch(showPanel, "show");
                pack();
                this.setVisible(true);
            } else if (evt.getNewValue().equals(AuthorizeStatus.ERROR_WHILE_AUTHORIZING)) {
                JOptionPane.showMessageDialog(authFrame, "Упс) Неверный пароль!", "Ошибка авторизации", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void initListeners() {
        Root root = Root.get();
        root.addPropertyChangeListener(this);
        addPropertyChangeListener(controller);
    }
}
