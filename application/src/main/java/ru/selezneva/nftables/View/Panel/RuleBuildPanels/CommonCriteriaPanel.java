package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.text.MaskFormatter;

import java.io.IOException;
import java.text.ParseException;

import java.util.Collections;

import lombok.Getter;

import ru.selezneva.nftables.Model.Chain;
import ru.selezneva.nftables.Model.Interface;
import ru.selezneva.nftables.Model.criteria.CommonCriteriaModel;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Design.DesignUtill;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import static ru.selezneva.nftables.View.utill.PanelUtill.initCheckBoxListener;

/**
 * Панель для ввода значений для общих параметров при создании правила.
 */
public class CommonCriteriaPanel extends BasePanel implements UserChoiceDataSupplier {
    private final String[] tables = {"FILTER", "NAT", "MANGLE"};
    private final JTextField sIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    private final JTextField dIP = new JFormattedTextField(new MaskFormatter("###.###.#.#"));
    private final JTextField packageLength = new JFormattedTextField(new MaskFormatter("#####-####"));
    private final JCheckBox sourceIP = new JCheckBox("IP отправителя:");
    private final JCheckBox destIPCheckbox = new JCheckBox("IP получателя:");
    private final JCheckBox interfaceInCheckbox = new JCheckBox("С интерфейса");
    private final JCheckBox interfaceOutCheckbox = new JCheckBox("От интерфейса ");
    private final JCheckBox packageLengthCheckbox = new JCheckBox("Длина пакета");
    private final JCheckBox fragmentsCheckbox = new JCheckBox("Фрагменты"); //Да/Нет
    private final JComboBox<String> table = new JComboBox<>(tables);
    private JComboBox<String> chain;
    private JComboBox<String> interfceIn;
    private JComboBox<String> interfaceOut;
    @Getter
    private CommonCriteriaModel criteriaModel = CommonCriteriaModel.builder().build();

    /**
     * .
     * @throws IOException при инициализации цепочек
     * @throws ParseException MaskFormatter
     */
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

        DesignUtill.setDefaultInputDesign(table, chain, sIP, dIP, interfceIn, interfaceOut);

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
        initCheckBoxListener(sourceIP, Collections.singletonList(sIP));
        initCheckBoxListener(destIPCheckbox, Collections.singletonList(dIP));
        initCheckBoxListener(interfaceInCheckbox, Collections.singletonList(interfceIn));
        initCheckBoxListener(interfaceOutCheckbox, Collections.singletonList(interfaceOut));
        initCheckBoxListener(packageLengthCheckbox, Collections.singletonList(packageLength));

    }

    /**
     * Собрать значения введенные пользователем.
     *
     * @return UserChoiceDataConsumer
     */
    @Override
    public UserChoiceDataConsumer gatherData() {
        this.criteriaModel = CommonCriteriaModel.builder().sourceIP(PanelUtill.getSelectedCriteriaFieldValue(sourceIP, sIP))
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
