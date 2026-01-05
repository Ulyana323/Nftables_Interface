package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.View.Panel.PanelSwitcher;
import ru.selezneva.nftables.View.Panel.ShowPanel.ShowPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.ParseException;

public class MainFrame extends BaseFrame {
    private final PanelSwitcher panelSwitcher = PanelSwitcher.get();
    private final FrameSwitcher frameSwitcher = FrameSwitcher.get();
    JPanel showPanel = new ShowPanel();
    JFrame buildRules = new RuleBuilderFrame();
    JFrame auth = new AuthorizationFrame();
    JFrame tableCreateFrame = new TableCreateFrame();
    JFrame chainCreateFrame = new ChainCreateFrame();

    public MainFrame() throws ParseException {
        super("NFTables GUI Manager");
        setLayout(new BorderLayout());
        panelSwitcher.addWhatToSwitch(showPanel, "show");
        frameSwitcher.addWhatToSwitch(buildRules, "builder");
        frameSwitcher.addWhatToSwitch(auth, "auth");
        frameSwitcher.addWhatToSwitch(tableCreateFrame, "newTable");
        frameSwitcher.addWhatToSwitch(chainCreateFrame, "newChain");
        add(panelSwitcher, BorderLayout.CENTER);
        panelSwitcher.switchIt("show");
        frameSwitcher.switchIt("auth");
        frameSwitcher.switchIt("builder");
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
                panelSwitcher.switchIt("builder");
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
        JMenuItem deleteTable = new JMenuItem("Удалить");
        JMenuItem addChain = new JMenuItem("Создать");
        addChain.addActionListener((ActionEvent e) -> {
            if (e.getSource().equals(addChain)) {
                frameSwitcher.switchIt("newChain");
            }
        });
        JMenuItem editChain = new JMenuItem("Редактировать");
        JMenuItem deleteChain = new JMenuItem("Удалить");
        JMenu rules = new JMenu("Правила");
        JMenu tables = new JMenu("Таблицы");
        JMenu chains = new JMenu("Цепочки");
        JMenu sets = new JMenu("Наборы");
        JMenu config = new JMenu("Настройки");
        JMenu help = new JMenu("Помощь");

        jMenu.add(filе);
        jMenu.add(rules);
        jMenu.add(tables);
        jMenu.add(chains);
        jMenu.add(sets);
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

        return jMenu;
    }

}
