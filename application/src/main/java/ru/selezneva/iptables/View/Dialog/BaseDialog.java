package ru.selezneva.iptables.View.Dialog;

import ru.selezneva.iptables.View.Design.enums.Colors;

import javax.swing.*;
import java.awt.*;

public abstract class BaseDialog extends JDialog {


    public BaseDialog(String title, JFrame owner) {
        super(owner, title, true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(owner);
        initView();
        initListeners();
    }

    private void initView(){
        setBackground(Colors.FIELD_FOR_INPUT.getColor());
        setLayout(new BorderLayout());
        getContentPane().setBackground(Colors.DIALOG_BACKGROUND.getColor());
    }
    private void initListeners(){

    }

}
