package ru.selezneva.nftables;

import javax.swing.*;
import javax.swing.event.MenuDragMouseEvent;
import javax.swing.event.MenuDragMouseListener;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        super("NFTables GUI Manager");

        setSize(new Dimension(500,500));
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setJMenuBar(createUpMenu());
        add(createSouthPanel());
        add(createNorthPanel());
        setLayout(new BoxLayout(this.getContentPane(),BoxLayout.Y_AXIS));

        setSize(new Dimension(500,500));

    }
    private JMenuBar createUpMenu()
    {
        JMenuBar jMenu = new JMenuBar();
        JMenu filе = new JMenu("Файл");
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
        return jMenu;
    }


    private JPanel createSouthPanel()
    {
        JPanel jPanel= new JPanel();
        jPanel.setVisible(true);
        JLabel jLabel = new JLabel("SOUTH");
        jPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        jPanel.add(jLabel);
        jPanel.setSize(new Dimension(500,500));
        jPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return jPanel;
    }
    private JPanel createNorthPanel()
    {
        JPanel jPanel= new JPanel();
        JLabel jLabel = new JLabel("NORTH");
        jPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        jPanel.add(jLabel);
        jPanel.setVisible(true);
        jPanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        jPanel.setSize(new Dimension(500,500));
        jPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return jPanel;
    }
}
