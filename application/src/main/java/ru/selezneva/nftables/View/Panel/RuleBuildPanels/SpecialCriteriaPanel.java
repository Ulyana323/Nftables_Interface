package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.SpinnerNumberModel;
import javax.swing.text.MaskFormatter;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import lombok.Getter;

import ru.selezneva.nftables.Model.criteria.SpecialCriteriaModel;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Design.DesignUtill;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

/**
 * Панель для ввода значений для специальных параметров при создании правила.
 */
public class SpecialCriteriaPanel extends BasePanel implements UserChoiceDataSupplier {

    private final JTextField sMAc = new JFormattedTextField(new MaskFormatter("##:##:##:##:##:##"));
    private final JComboBox<String> opCombo = new JComboBox<>();
    private final JComboBox<String> ipCombo = new JComboBox<>();
    private final JCheckBox sourceMACCheckBox = new JCheckBox("MAC адрес источника:");
    private final JToggleButton stateINVAID = new JToggleButton("INVALID");
    private final JToggleButton stateESTABLISHED = new JToggleButton("ESTABLISHED");
    private final JToggleButton stateNEW = new JToggleButton("NEW");
    private final JToggleButton stateRELATED = new JToggleButton("RELATED");
    private final JCheckBox operationCheckBox = new JCheckBox("Операция");
    private final JCheckBox sourseIPCheckBox = new JCheckBox("IP отправителя");
    private final JSpinner ttl = new JSpinner(new SpinnerNumberModel(0, 0, 1000, 1));
    private final JCheckBox state = new JCheckBox("Состояние:");
    private final JCheckBox time = new JCheckBox("Время жизни:");
    @Getter
    private SpecialCriteriaModel model = SpecialCriteriaModel.Builder().build();

    /**
     * .
     *
     * @throws ParseException MaskFormatter
     */
    public SpecialCriteriaPanel() throws ParseException {
        super();
        initView();
        initListeners();
    }

    private void initView() {
        setLayout(new GridBagLayout());

        JPanel statPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        statPanel.add(stateESTABLISHED);
        statPanel.add(stateRELATED);
        statPanel.add(stateINVAID);
        statPanel.add(stateNEW);

        DesignUtill.setDefaultInputDesign(sMAc, ttl.getEditor());
        DesignUtill.setDefaultJMenu(stateESTABLISHED, stateRELATED, stateNEW, stateINVAID);


        add(sourceMACCheckBox, new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(5, 1, 5, 1), 0, 0));
        sourceMACCheckBox.setBackground(this.getBackground());
        sMAc.setColumns(20);
        add(sMAc, new GridBagConstraints(2, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(5, 1, 5, 1), 0, 0));

        add(state, new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(5, 1, 5, 1), 0, 0));
        state.setBackground(this.getBackground());
        add(statPanel, new GridBagConstraints(2, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(5, 1, 5, 1), 0, 0));

        add(time, new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(5, 1, 5, 1), 0, 0));
        time.setBackground(this.getBackground());

        add(ttl, new GridBagConstraints(2, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(5, 1, 5, 1), 0, 0));

        setBorder(BorderFactory.createLoweredBevelBorder());
    }

    private void initListeners() {
        time.addItemListener(e -> {
            ttl.setEnabled(time.isSelected());
        });
        ttl.setEnabled(time.isSelected());
        PanelUtill.initCheckBoxListener(sourseIPCheckBox, Collections.singletonList(ipCombo));
        PanelUtill.initCheckBoxListener(operationCheckBox, Collections.singletonList(opCombo));
        PanelUtill.initCheckBoxListener(sourceMACCheckBox, Collections.singletonList(sMAc));
        List<JToggleButton> statesList = new ArrayList<>();
        statesList.add(stateESTABLISHED);
        statesList.add(stateNEW);
        statesList.add(stateINVAID);
        statesList.add(stateRELATED);
        PanelUtill.initCheckBoxListener(state, statesList);
    }

    /**
     * Собрать значения введенные пользователем.
     *
     * @return UserChoiceDataConsumer
     */
    @Override
    public UserChoiceDataConsumer gatherData() {
        this.model = SpecialCriteriaModel.Builder()
                .sMac(PanelUtill.getSelectedCriteriaFieldValue(sourceMACCheckBox, sMAc))
                .TTL(PanelUtill.getSelectedCriteriaNumberFromSpinner(time, ttl))
                .state(PanelUtill.getStatesFromToggleButtons(state, stateESTABLISHED, stateNEW, stateINVAID, stateRELATED))
                .build();
        return this.model;
    }
}
