package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import lombok.Getter;
import ru.selezneva.nftables.Model.Chain;
import ru.selezneva.nftables.Model.Interface;
import ru.selezneva.nftables.Model.Root;
import ru.selezneva.nftables.Model.criteria.CommonCriteriaModel;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Design.DesignUtill;
import ru.selezneva.nftables.View.Design.enums.Colors;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.io.IOException;
import java.text.ParseException;
import java.util.Collections;

import static ru.selezneva.nftables.View.utill.PanelUtill.initCheckBoxlistener;

public class CommonCriteriaPanel extends BasePanel implements UserChoiceDataSupplier {
    @Getter
    private CommonCriteriaModel criteriaModel = CommonCriteriaModel.Builder().build();
    Root root = Root.get();
    private String[] tables = {"FILTER", "NAT", "MANGLE"};
    JComboBox<String> table = new JComboBox<>(tables);
    JComboBox<String> chain;
    JTextField sIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JTextField dIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    JComboBox<String> interfceIn;
    JComboBox<String> interfaceOut;
    JTextField packageLength = new JFormattedTextField(new MaskFormatter("#####-####"));
    JCheckBox sourceIP = new JCheckBox("IP отправителя:");
    JCheckBox destIPCheckbox = new JCheckBox("IP получателя:");
    JCheckBox interfaceInCheckbox = new JCheckBox("С интерфейса");
    JCheckBox interfaceOutCheckbox = new JCheckBox("От интерфейса ");
    JCheckBox packageLengthCheckbox = new JCheckBox("Длина пакета");
    JCheckBox fragmentsCheckbox = new JCheckBox("Фрагменты");//Да/Нет


    public CommonCriteriaPanel() throws IOException, ParseException {
        super();
        initChains();
        initInterfaces();
        initView();
        initListeners();
    }

    private void initChains() {
        String[] chains = new String[criteriaModel.getChains().size()];
        for (int i = 0; i < chains.length; i++) {
            Chain curChain = (Chain) criteriaModel.getChains().get(i);
            chains[i] = curChain.getChainName();
        }
        this.chain = new JComboBox<>(chains);
    }
    private void initInterfaces() throws IOException {
        String[] interfaces = new String[criteriaModel.getInterfaces().size()];
        for (int i = 0; i < interfaces.length; i++) {
            Interface curInt = (Interface) criteriaModel.getInterfaces().get(i);
            interfaces[i] = curInt.getInterfaceName();
        }
        this.interfaceOut = new JComboBox<>(interfaces);
        this.interfceIn = new JComboBox<>(interfaces);
    }

    private void initView() {

        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createLoweredBevelBorder());

        DesignUtill.setDefaultInputDesign(table,chain,sIP,dIP,interfceIn,interfaceOut);

        add(new JLabel("Таблица:"), new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 10));

        add(table, new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        add(new JLabel("Цепочка:"), new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 10));

        add(chain, new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        add(sourceIP, new GridBagConstraints(2, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(3, 12, 3, 1), 0, 0));
        sourceIP.setBackground(this.getBackground());

        add(sIP, new GridBagConstraints(3, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 5), 0, 0));

        add(destIPCheckbox, new GridBagConstraints(2, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(3, 12, 3, 1), 0, 0));
        destIPCheckbox.setBackground(this.getBackground());

        add(dIP, new GridBagConstraints(3, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 5), 0, 0));

        add(new JLabel("Дополнительно: "), new GridBagConstraints(0, 4, 4, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 3, 10));

        add(interfaceInCheckbox, new GridBagConstraints(1, 5, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));
        interfaceInCheckbox.setBackground(this.getBackground());

        add(interfceIn, new GridBagConstraints(2, 5, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(interfaceOutCheckbox, new GridBagConstraints(1, 6, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));
        interfaceOutCheckbox.setBackground(this.getBackground());

        add(interfaceOut, new GridBagConstraints(2, 6, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        add(fragmentsCheckbox, new GridBagConstraints(1, 7, 1, 1, 0.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));
        fragmentsCheckbox.setBackground(this.getBackground());

    }


    private void initListeners() {
        initCheckBoxlistener(sourceIP, Collections.singletonList(sIP));
        initCheckBoxlistener(destIPCheckbox, Collections.singletonList(dIP));
        initCheckBoxlistener(interfaceInCheckbox, Collections.singletonList(interfceIn));
        initCheckBoxlistener(interfaceOutCheckbox, Collections.singletonList(interfaceOut));
        initCheckBoxlistener(packageLengthCheckbox, Collections.singletonList(packageLength));

    }

    @Override
    public UserChoiceDataConsumer gatherData() {
        this.criteriaModel = CommonCriteriaModel.Builder().sourceIP(PanelUtill.getSelectedCriteriaFieldValue(sourceIP, sIP))
                .destIP(PanelUtill.getSelectedCriteriaFieldValue(destIPCheckbox, dIP))
                .fromInterface((String) PanelUtill.getSelectedCriteriaComboBoxValue(interfaceInCheckbox, interfceIn))
                .toInterface((String) PanelUtill.getSelectedCriteriaComboBoxValue(interfaceOutCheckbox, interfaceOut))
                .fragments(fragmentsCheckbox.isSelected())
                .table(table.getSelectedItem().toString().toLowerCase())
                .chain(chain.getSelectedItem().toString())
                .build();
        return this.criteriaModel;
    }
}
