package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.View.Dialog.*;
import ru.selezneva.nftables.View.Panel.PanelSwitcher;
import ru.selezneva.nftables.View.Panel.ShowPanel.ShowPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.ParseException;

public class MainFrame extends BaseFrame {
    private final PanelSwitcher panelSwitcher = PanelSwitcher.get();
    private final Switcher frameSwitcher = Switcher.get();
    JPanel showPanel = new ShowPanel();
    JDialog buildRulesDialog;
    JDialog authDialog;
    JDialog tableCreateDialog;
    JDialog chainCreateDialog;
    JDialog expertModeDialog;
    JDialog tableListDialog;

    public MainFrame() throws ParseException {
        super("NFTables GUI Manager");
        setLayout(new BorderLayout());
        expertModeDialog = new ExpertModeDialog(this);
        buildRulesDialog= new RuleBuilderDialog(this);
        authDialog=new AuthorizationDialog(this);
        tableCreateDialog= new TableCreateDialog(this);
        chainCreateDialog=new ChainCreateDialog(this);
        tableListDialog = new TableListDialog(this);


        panelSwitcher.addWhatToSwitch(showPanel, "show");
        frameSwitcher.addWhatToSwitch(buildRulesDialog, "builder");
        frameSwitcher.addWhatToSwitch(authDialog, "auth");
        frameSwitcher.addWhatToSwitch(tableCreateDialog, "newTable");
        frameSwitcher.addWhatToSwitch(chainCreateDialog, "newChain");
        frameSwitcher.addWhatToSwitch(expertModeDialog, "expert");
        frameSwitcher.addWhatToSwitch(tableListDialog, "tableList");
        add(panelSwitcher, BorderLayout.CENTER);
       // frameSwitcher.switchIt("auth");
       // panelSwitcher.switchIt("tableList");
        panelSwitcher.switchIt("show");

        //  frameSwitcher.switchIt("builder");
     //   frameSwitcher.switchIt("expert");
//        frameSwitcher.switchIt("newTable");
//        frameSwitcher.switchIt("newChain");


        setSize(new Dimension(500, 300));
        setVisible(true);
        setJMenuBar(createUpMenu());
    }

    private void initListeners() {

    }

    private JMenuBar createUpMenu() {
        JMenuBar jMenu = new JMenuBar();
        JMenu filе = new JMenu("Файл");
        JMenuItem addRule = new JMenuItem("Создать");
        addRule.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(addRule)) {
               frameSwitcher.switchIt("builder");
            }
        });
        JMenuItem editRule = new JMenuItem("Редактировать");
        JMenuItem deleteRule = new JMenuItem("Удалить");
        JMenuItem addTable = new JMenuItem("Создать");
        addTable.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(addTable)) {
                frameSwitcher.switchIt("newTable");
            }
        });
        JMenuItem editTable = new JMenuItem("Редактировать");
        editTable.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(editTable)) {
                frameSwitcher.switchIt("tableList");
            }
        });
        JMenuItem deleteTable = new JMenuItem("Удалить");
        JMenuItem addChain = new JMenuItem("Создать");
        addChain.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(addChain)) {
                frameSwitcher.switchIt("newChain");
            }
        });

        JMenuItem openExpert = new JMenuItem("Открыть");
        openExpert.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(openExpert)) {
                new ExpertModeDialog(this);
                frameSwitcher.switchIt("expert");
            }
        });
        JMenuItem editChain = new JMenuItem("Редактировать");
        JMenuItem deleteChain = new JMenuItem("Удалить");
        JMenu rules = new JMenu("Правила");
        JMenu tables = new JMenu("Таблицы");
        JMenu chains = new JMenu("Цепочки");
        JMenu expert = new JMenu("Эксперт");
        JMenu config = new JMenu("Настройки");
        JMenu help = new JMenu("Помощь");

        jMenu.add(filе);
        jMenu.add(rules);
        jMenu.add(tables);
        jMenu.add(chains);
        jMenu.add(expert);
        jMenu.add(config);
        jMenu.add(help);

        rules.add(addRule);
        rules.add(deleteRule);
        rules.add(editRule);

        tables.add(addTable);
        tables.add(editTable);
        tables.add(deleteTable);

        chains.add(addChain);
        chains.add(deleteChain);
        chains.add(editChain);

        expert.add(openExpert);


        return jMenu;
    }

}
