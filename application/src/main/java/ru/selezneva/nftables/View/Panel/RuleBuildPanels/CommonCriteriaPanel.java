package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.Controller.Parsing.ChainsParser;
import ru.selezneva.nftables.Model.Chain;
import ru.selezneva.nftables.Model.criteria.CommonCriteriaModel;
import ru.selezneva.nftables.Model.Root;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.text.ParseException;
import java.util.Collections;

import static ru.selezneva.nftables.View.utill.PanelUtill.initCheckBoxlistener;

public class CommonCriteriaPanel extends BasePanel implements PropertyChangeListener {
    private  CommonCriteriaModel criteriaModel;
    Root root = Root.get();
    private String[] tables = {"filter","nat","mangle"};
    JComboBox<String> table = new JComboBox<>(tables);
    JComboBox<String> chain;
    JTextField sIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JTextField dIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JTextField sP = new JFormattedTextField(new MaskFormatter("####"));
    JTextField dP = new JFormattedTextField(new MaskFormatter("#####"));
    JComboBox<String> interfceIn = new JComboBox<>();
    JComboBox<String> interfaceOut = new JComboBox<>();
    JComboBox<String> fragments = new JComboBox<>();
    JTextField packageLength = new JFormattedTextField(new MaskFormatter("#####-####"));
    JCheckBox sourceIP = new JCheckBox("IP отправителя:");
    JCheckBox destIPCheckbox = new JCheckBox("IP получателя:");
    JCheckBox protocolCheckbox = new JCheckBox("Протокол:");
    JCheckBox sourcePortCheckbox = new JCheckBox("Порт отправителя:");
    JCheckBox destPortCheckbox = new JCheckBox("Порт получателя:");
    JCheckBox interfaceInCheckbox = new JCheckBox("С интерфейса");
    JCheckBox interfaceOutCheckbox = new JCheckBox("От интерфейса ");
    JCheckBox packageLengthCheckbox = new JCheckBox("Длина пакета");
    JCheckBox fragmentsCheckbox = new JCheckBox("Фрагменты");//Да/Нет
    private String[] protocols = {"tcp", "udp", "icmp", "любой"};
    JComboBox<String> protocolCheck = new JComboBox<>(protocols);

    JButton next = new JButton("далее");
    JButton back = new JButton("назад");


    public CommonCriteriaPanel() throws IOException, ParseException {
        String[] chains=new String[criteriaModel.getChains().size()];
        for(int i=0;i<criteriaModel.getChains().size();i++){
            Chain curChain=(Chain)criteriaModel.getChains().get(i);
            chains[i]=curChain.getChainName();
        }
        this.chain=new JComboBox<>(chains);

        root.addPropertyChangeListener(this);
        initView();
        initListeners();
    }
    private void initChains() throws IOException {

    }

    private void initView(){

        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createTitledBorder("IPV4/IPV6"));

        add(new JLabel("Таблица:"), new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.CENTER, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        add(table, new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        add(new JLabel("Цепочка:"), new GridBagConstraints(2, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 10));

        add(chain, new GridBagConstraints(3, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        add(protocolCheckbox, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(protocolCheck, new GridBagConstraints(1, 1, 3, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        initCheckBoxlistener(protocolCheckbox, Collections.singletonList(protocolCheck));
        add(sourceIP, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(sIP, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(destIPCheckbox, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(dIP, new GridBagConstraints(3, 2, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(sIP, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(sourcePortCheckbox, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(sP, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(destPortCheckbox, new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(dP, new GridBagConstraints(3, 3, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(new JLabel("Дополнительно: "), new GridBagConstraints(0, 4, 4, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 3, 10));

        add(interfaceInCheckbox, new GridBagConstraints(2, 5, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(interfceIn, new GridBagConstraints(3, 5, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(interfaceOutCheckbox, new GridBagConstraints(2, 6, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(interfaceOut, new GridBagConstraints(3, 6, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(fragmentsCheckbox, new GridBagConstraints(2, 7, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(fragments, new GridBagConstraints(3, 7, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));
    }

    private JPanel createButtonPanel(){
        JPanel jpanel= new JPanel();
        jpanel.add(back);
        jpanel.add(next);
        return jpanel;
    }

    private void initListeners(){
        protocolCheckbox.addActionListener(e->{
            if(e.getSource().equals(protocolCheckbox)){
                ChainsParser parceChains= new ChainsParser();
                parceChains.parse();
            }
        });
        initCheckBoxlistener(sourceIP, Collections.singletonList(sIP));
        initCheckBoxlistener(destIPCheckbox, Collections.singletonList(dIP));
        initCheckBoxlistener(sourcePortCheckbox, Collections.singletonList(sP));
        initCheckBoxlistener(destPortCheckbox, Collections.singletonList(dP));
        initCheckBoxlistener(interfaceInCheckbox, Collections.singletonList(interfceIn));
        initCheckBoxlistener(interfaceOutCheckbox, Collections.singletonList(interfaceOut));
        initCheckBoxlistener(packageLengthCheckbox, Collections.singletonList(packageLength));
        initCheckBoxlistener(fragmentsCheckbox, Collections.singletonList(fragments));

    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if(evt.getPropertyName().equals("auth") && root.isAuthorized()){
            try {
                initChains();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void gatherValues(){
      this.criteriaModel = CommonCriteriaModel.Builder().sourceIP(PanelUtill.getSelectedCriteriaFieldValue(sourceIP,sIP))
              .destIP(PanelUtill.getSelectedCriteriaFieldValue(destIPCheckbox,dIP))
              .sourcePort(PanelUtill.getSelectedCriteriaFieldValue(sourcePortCheckbox,sP))
              .destPort(PanelUtill.getSelectedCriteriaFieldValue(destPortCheckbox,dP))
              .fromInterface((String) PanelUtill.getSelectedCriteriaComboBoxValue(interfaceInCheckbox,interfceIn))
              .toInterface((String) PanelUtill.getSelectedCriteriaComboBoxValue(interfaceOutCheckbox,interfaceOut))
              .protocol((String) PanelUtill.getSelectedCriteriaComboBoxValue(protocolCheckbox,protocolCheck))
              .fragments(fragmentsCheckbox.isSelected())
              .table(table.getSelectedItem().toString())
              .chain(chain.getSelectedItem().toString())
              .build();
    }
}
