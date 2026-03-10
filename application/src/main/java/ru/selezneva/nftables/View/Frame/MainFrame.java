package ru.selezneva.nftables.View.Frame;

import lombok.Getter;
import lombok.Setter;
import ru.selezneva.nftables.Controller.Operations.auth.AuthorizeStatus;
import ru.selezneva.nftables.Controller.MainController;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;
import ru.selezneva.nftables.Model.Root;
import ru.selezneva.nftables.View.Design.DesignUtill;
import ru.selezneva.nftables.View.Design.enums.Colors;
import ru.selezneva.nftables.View.Dialog.ChainCreateDialog;
import ru.selezneva.nftables.View.Dialog.ExpertModeDialog;
import ru.selezneva.nftables.View.Dialog.HelpDialog;
import ru.selezneva.nftables.View.Dialog.RuleBuilderDialog;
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
    private final FrameSwitcher frameSwitcher = FrameSwitcher.get();
    private final MainController controller = MainController.get();

    @Getter
    @Setter
    ShowPanel showPanel;
    RuleBuilderDialog buildRulesDialog;
    @Getter
    AuthorizationFrame authFrame = new AuthorizationFrame();
    @Setter
    ChainCreateDialog chainCreateDialog;
    ExpertModeDialog expertModeDialog = new ExpertModeDialog(this);
    HelpDialog helpWindow;
    JFrame monitoringFrame;

    public MainFrame() {
        super("Iptables GUI");
        init();
        initLayout();
        initListeners();
        frameSwitcher.switchIt("auth");
    }

    private void init() {
        controller.setMainFrame(this);

        //monitoringFrame = new MonitoringFrame();
        frameSwitcher.addWhatToSwitch(authFrame, "auth");
        frameSwitcher.addWhatToSwitch(expertModeDialog, "expert");
        // frameSwitcher.addWhatToSwitch(monitoringFrame, "help");
    }

    private void initLayout() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(1200, 400));
        setVisible(false);
        setJMenuBar(createUpMenu());
        setLocationRelativeTo(null);
        setBackground(Colors.FIELD_FOR_INPUT.getColor());
        add(panelSwitcher, BorderLayout.CENTER);

        pack();
    }

    public void initRuleBuilder() {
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
                controller.operationDoing(OperationType.ADD_RULE);
            }
        });
        JMenuItem deleteRule = new JMenuItem("Удалить выбранное");
        deleteRule.addActionListener((ActionEvent e) -> {
            controller.operationDoing(OperationType.DELETE_RULE);
        });

        JMenuItem addChain = new JMenuItem("Создать");
        addChain.addActionListener((ActionEvent e) -> {
            controller.operationDoing(OperationType.ADD_CHAIN);
        });

        JMenuItem openExpert = new JMenuItem("Открыть");
        openExpert.addActionListener((ActionEvent e) -> {
            frameSwitcher.switchIt("expert");
        });

        JMenuItem editChain = new JMenuItem("Редактировать");
        editChain.addActionListener((ActionEvent e) -> {
            controller.operationDoing(OperationType.EDIT_CHAIN);
        });
        JMenuItem openHelp = new JMenuItem("Открыть");
        openHelp.addActionListener((ActionEvent e) -> {
            helpWindow = new HelpDialog(this);
            pcs.firePropertyChange("help",0,1);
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

        help.add(openHelp);

        jMenu.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        DesignUtill.setDefaultJMenu(rules, chains, expert, help);


        return jMenu;
    }

    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        pcs.addPropertyChangeListener(pcl);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (evt.getPropertyName().equals("auth")) {
            if (evt.getNewValue().equals(AuthorizeStatus.AUTHORIZED)) {
                controller.operationDoing(OperationType.AUTH);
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
