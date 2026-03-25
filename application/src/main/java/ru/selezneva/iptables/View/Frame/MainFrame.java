package ru.selezneva.iptables.View.Frame;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.beans.PropertyChangeSupport;

import lombok.Getter;
import lombok.Setter;

import java.awt.event.ActionEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.text.ParseException;

import ru.selezneva.iptables.Controller.Operations.auth.AuthorizeStatus;
import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.Controller.Operations.enums.OperationType;
import ru.selezneva.iptables.Model.Root;
import ru.selezneva.iptables.View.Design.DesignUtill;
import ru.selezneva.iptables.View.Design.enums.Colors;
import ru.selezneva.iptables.View.Dialog.ChainCreateDialog;
import ru.selezneva.iptables.View.Dialog.ExpertModeDialog;
import ru.selezneva.iptables.View.Dialog.HelpDialog;
import ru.selezneva.iptables.View.Dialog.RuleBuilderDialog;
import ru.selezneva.iptables.View.Panel.PanelSwitcher;
import ru.selezneva.iptables.View.Panel.ShowPanel.ShowPanel;

/**
 * Главное окно
 */
public class MainFrame extends BaseFrame implements PropertyChangeListener {
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private final PanelSwitcher panelSwitcher = PanelSwitcher.get();
    private final FrameSwitcher frameSwitcher = FrameSwitcher.get();
    private final MainController controller = MainController.get();

    @Getter
    @Setter
    private ShowPanel showPanel;
    private RuleBuilderDialog buildRulesDialog;
    @Setter
    private ChainCreateDialog chainCreateDialog;
    @Getter
    private final AuthorizationFrame authFrame = new AuthorizationFrame();
    private final ExpertModeDialog expertModeDialog = new ExpertModeDialog(this);
    private HelpDialog helpWindow;

    /**
     * Конструктор
     */
    public MainFrame() {
        super("Iptables GUI");
        init();
        initLayout();
        initListeners();
        frameSwitcher.switchIt("auth");
    }

    private void init() {
        controller.setMainFrame(this);
        frameSwitcher.addWhatToSwitch(authFrame, "auth");
        frameSwitcher.addWhatToSwitch(expertModeDialog, "expert");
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

    /**
     * Инициализация диалога для создания нового правила
     */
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
            pcs.firePropertyChange("help", 0, 1);
        });

        JMenu rules = new JMenu("Правила");
        JMenu chains = new JMenu("Цепочки");
        JMenu expert = new JMenu("Эксперт");
        JMenu help = new JMenu("Помощь");

        jMenu.add(rules);
        jMenu.add(chains);
        jMenu.add(expert);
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

    /**
     * Добавить слушателя
     * @param pcl  the PropertyChangeListener to be added
     *
     */
    public void addPropertyChangeListener(final PropertyChangeListener pcl) {
        pcs.addPropertyChangeListener(pcl);
    }

    @Override
    public void propertyChange(final PropertyChangeEvent evt) {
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
