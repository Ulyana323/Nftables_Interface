package ru.selezneva.iptables.View.Dialog;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.ExpertMode.ExpertService;
import ru.selezneva.iptables.Controller.LinuxCommandExecutor;
import ru.selezneva.iptables.View.Design.DesignComponentsFactory;
import ru.selezneva.iptables.View.Design.enums.ButtonTypes;
import ru.selezneva.iptables.View.Design.enums.Colors;
import ru.selezneva.iptables.View.KeyListen;

/**
 * Диалог окна эксперта
 */
public class ExpertModeDialog extends BaseDialog {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final JTextArea console = new JTextArea("Поле для ввода сырых команд", 10, 30);
    private final JButton yes = DesignComponentsFactory.createDesignedButton("применить", ButtonTypes.ENTER);
    private final JButton no = DesignComponentsFactory.createDesignedButton("выйти", ButtonTypes.EXIT);
    private final JButton check = DesignComponentsFactory.createDesignedButton("очистить", ButtonTypes.DEFAULT);
    private final Font consoleFont = new Font("Monospaced", Font.PLAIN, 14);

    /**
     * Конструктор
     * @param owner владелец диалога
     */
    public ExpertModeDialog(final JFrame owner) {
        super("Режим эксперта - RAW команды", owner);
        setLayout(new BorderLayout(10, 10));
        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        initView();
        initListeners();
        setSize(600, 500);
        setLocationRelativeTo(owner);
        setResizable(false);
    }

    private void initView() {
        JScrollPane scrollPane = new JScrollPane(console);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.add(yes, new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));
        buttonPanel.add(check, new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));
        buttonPanel.add(no, new GridBagConstraints(2, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));
        buttonPanel.setBackground(Colors.DIALOG_BACKGROUND.getColor());

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        console.setLineWrap(true);
        console.setWrapStyleWord(true);
        console.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        console.setBorder(BorderFactory.createLoweredBevelBorder());

        console.setFont(consoleFont);

    }

    private void enterCommand() {
        try {
            String[] outputText = console.getText().split(" ");
            String answ = ExpertService.enterRawNFTCommand(LinuxCommandExecutor.getInstance(), outputText);
            if (!console.getText().contains("iptables")) {
                JOptionPane.showMessageDialog(this, "Это не команда iptables!", "Ошибка!", JOptionPane.ERROR_MESSAGE);
                return;
            }
            console.setText(answ);
            JOptionPane.showMessageDialog(this, "ОК!", "Успешно введена команда!", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException | ExecutionException | InterruptedException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка при вводе команды iptables!", "Ошибка!", JOptionPane.ERROR_MESSAGE);
            logger.error(ex.getMessage());
        }
    }

    private void initListeners() {
        no.addActionListener(e -> {
            if (e.getSource().equals(no)) {
                dispose();
            }
        });
        yes.addActionListener(e -> {
            if (e.getSource().equals(yes)) {
                enterCommand();
            }
        });
        check.addActionListener(e -> {
            if (e.getSource().equals(check)) {
                console.setText("");
            }
        });
        console.addKeyListener(new KeyListen() {
            @Override
            protected void key(final KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    enterCommand();
                }
            }
        });
    }


}
