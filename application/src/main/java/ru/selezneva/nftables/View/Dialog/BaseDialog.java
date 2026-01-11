package ru.selezneva.nftables.View.Dialog;

import javax.swing.*;
import java.awt.*;

public abstract class BaseDialog extends JDialog {
    public BaseDialog(String title, JFrame owner) {
        super(owner, title, true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
    }
}
