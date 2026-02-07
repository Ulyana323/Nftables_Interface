package ru.selezneva.nftables.View.Panel;

import ru.selezneva.nftables.View.Design.enums.Colors;

import javax.swing.*;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public abstract class BasePanel extends JPanel  {

    public BasePanel(){
        initView();
    }
    private void initView(){
       setBackground(Colors.FIELD_FOR_INPUT.getColor());
    }

    //protected abstract JPanel createIt();

}
