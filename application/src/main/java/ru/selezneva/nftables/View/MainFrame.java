package ru.selezneva.nftables.View;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel cardPanel;
    JPanel showPanel;
    public MainFrame() {
        super("NFTables GUI Manager");
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        createShowPanel();
        setLayout(cardLayout);
        cardPanel.add(showPanel,"show");
        cardPanel.add(new RuleBuilderPanel(),"builder");
        add(cardPanel, BorderLayout.CENTER);
        cardLayout.show(cardPanel,"builder");


        setSize(new Dimension(500, 500));
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setJMenuBar(createUpMenu());


    }

    private JMenuBar createUpMenu() {
        JMenuBar jMenu = new JMenuBar();
        JMenu filе = new JMenu("Файл");
        JMenuItem addRule = new JMenuItem("Создать");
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

    public void showPanel(String panelName) {
        cardLayout.show(cardPanel, panelName);
    }




}
