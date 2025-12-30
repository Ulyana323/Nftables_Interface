package ru.selezneva.nftables.View.Frame;

import ru.selezneva.nftables.View.LeftShowPanel;
import ru.selezneva.nftables.View.Panel.PanelSwitcher;
import ru.selezneva.nftables.View.RightShowPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.ParseException;

public  class MainFrame extends JFrame {
    private final PanelSwitcher panelSwitcher= PanelSwitcher.get();
    JPanel showPanel;
    public MainFrame() throws ParseException {
        super("NFTables GUI Manager");
        createShowPanel();
        setLayout(new BorderLayout());
        panelSwitcher.addWhatToSwitch(showPanel,"show");
       // panelSwitcher.addWhatToSwitch(,"builder");
        add(panelSwitcher, BorderLayout.CENTER);

       panelSwitcher.switchIt("builder");


        setSize(new Dimension(1200, 1000));
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(false);
        setJMenuBar(createUpMenu());
       // RuleBuilderFrame ruleBuilderFrame=new RuleBuilderFrame();
        AuthorizationFrame authorizationFrame= new AuthorizationFrame();
    }

    private void initListeners()
    {

    }

    private JMenuBar createUpMenu() {
        JMenuBar jMenu = new JMenuBar();
        JMenu filе = new JMenu("Файл");
        JMenuItem addRule = new JMenuItem("Создать");
        addRule.addActionListener((ActionEvent e)->{
            if(e.getSource().equals(addRule)){
             panelSwitcher.switchIt("builder");}
        });
        JMenuItem editRule = new JMenuItem("Редактировать");
        JMenuItem deleteRule = new JMenuItem("Удалить");
        JMenuItem addTable = new JMenuItem("Создать");
        JMenuItem editTable = new JMenuItem("Редактировать");
        JMenuItem deleteTable = new JMenuItem("Удалить");
        JMenuItem addChain = new JMenuItem("Создать");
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


    private void createShowPanel() {
        showPanel = new JPanel();
        RightShowPanel rightShowPanel = new RightShowPanel();
        LeftShowPanel leftShowPanel = new LeftShowPanel();

        showPanel.setLayout(new BorderLayout());

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                leftShowPanel,
                rightShowPanel
        );
        splitPane.setDividerLocation(100); // Начальная позиция разделителя
        splitPane.setOneTouchExpandable(true); // Кнопки для быстрого расширения

        showPanel.add(splitPane, BorderLayout.CENTER);
    }





}
