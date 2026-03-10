package ru.selezneva.iptables.View.Dialog;

import ru.selezneva.iptables.Controller.LinuxCommandExecutor;
import ru.selezneva.iptables.View.Design.enums.Colors;
import ru.selezneva.iptables.View.utill.StringUtill;

import javax.swing.*;
import java.io.IOException;

public class HelpDialog extends JDialog  {

    LinuxCommandExecutor linuxCommandExecutor = LinuxCommandExecutor.getInstance();
    private String version;

    public HelpDialog(JFrame owner) {
        setBackground(Colors.FIELD_FOR_INPUT.getColor());
        setLocationRelativeTo(owner);
        init();
        initLayout();
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
    }

    private void initLayout() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("Версия iptables: "));
        panel.add(new JLabel(version));
        this.getContentPane().add(panel);
        setSize(300, 100);
    }

    private void init() {
        try {
            linuxCommandExecutor.execute("iptables", "-V");
            version = StringUtill.fromListToStr(linuxCommandExecutor.getLastInputText().subList(1,3));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
