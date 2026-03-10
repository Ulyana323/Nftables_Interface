package ru.selezneva.iptables.View.Panel;

import ru.selezneva.iptables.View.Design.enums.Colors;

import javax.swing.*;

public abstract class BasePanel extends JPanel  {

    public BasePanel(){
        initView();
    }
    private void initView(){
       setBackground(Colors.FIELD_FOR_INPUT.getColor());
    }

    //protected abstract JPanel createIt();

}
