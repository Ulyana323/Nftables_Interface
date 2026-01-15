package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.Controller.ExpertService;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ExpertModeDialog extends BaseDialog {

    JTextArea console = new JTextArea("Поле для ввода сырых команд", 10, 30);
    JButton yes = new JButton("сохранить");
    JButton no = new JButton("отмена");
    JButton check = new JButton("проверка синтаксиса");

    public ExpertModeDialog(JFrame owner) {
        super("Режим эксперта - RAW команды", owner);
        setLayout(new BorderLayout(10, 10));

        console.setFont(new Font("Monospaced", Font.PLAIN, 12));
        console.setLineWrap(true);
        console.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(console);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(yes);
        buttonPanel.add(check);
        buttonPanel.add(no);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        initListeners();
        setSize(500, 400);
        setLocationRelativeTo(owner);
        setResizable(false);
    }

    private void initListeners() {
        no.addActionListener(e -> {
            if (e.getSource().equals(no)) {
                dispose();
            }
        });
        yes.addActionListener(e -> {
            if (e.getSource().equals(yes)) {
                try {
                   String answ =  ExpertService.enterRawNFTCommand(console.getText().split(" "));
                    console.setText(answ);
                    System.out.println("OK");
                } catch (IOException | ExecutionException | InterruptedException ex) {
                    JOptionPane.showMessageDialog(this, "Ошибка при вводе команды nft!", "Ошибка!", JOptionPane.ERROR_MESSAGE);
                    System.out.println(ex.getMessage());
                }
            }
        });
    }


}
