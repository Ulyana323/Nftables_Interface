package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.View.Design.enums.Colors;

import javax.swing.*;
import java.awt.*;

public abstract class BaseDialog extends JDialog {
    public BaseDialog(String title, JFrame owner) {
        super(owner, title, true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(owner);
        initView();
    }

    private void initView(){
        setLayout(new BorderLayout());
        getContentPane().setBackground(Colors.DIALOG_BACKGROUND.getColor());
    }
}
