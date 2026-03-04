package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import lombok.Getter;
import ru.selezneva.nftables.Model.criteria.SpecialCriteriaModel;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Design.DesignUtill;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class SpecialCriteriaPanel extends BasePanel implements UserChoiceDataSupplier {

    @Getter
    private SpecialCriteriaModel model = SpecialCriteriaModel.Builder().build();
    JTextField sMAc = new JFormattedTextField(new MaskFormatter("##:##:##:##:##:##"));
    JComboBox<String> opCombo = new JComboBox<>();
    JComboBox<String> ipCombo = new JComboBox<>();
    JCheckBox sourceMACCheckBox = new JCheckBox("MAC адрес источника:");
    JToggleButton stateINVAID = new JToggleButton("INVALID");
    JToggleButton stateESTABLISHED = new JToggleButton("ESTABLISHED");
    JToggleButton stateNEW = new JToggleButton("NEW");
    JToggleButton stateRELATED = new JToggleButton("RELATED");
    JCheckBox operationCheckBox = new JCheckBox("Операция");
    JCheckBox sourseIPCheckBox = new JCheckBox("IP отправителя");
    JSpinner TTL = new JSpinner(new SpinnerNumberModel(0, 0, 1000, 1));
    JCheckBox state = new JCheckBox("Состояние:");
    JCheckBox time = new JCheckBox("Время жизни:");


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

        DesignUtill.setDefaultInputDesign(sMAc,TTL.getEditor());
        DesignUtill.setDefaultJMenu(stateESTABLISHED,stateRELATED,stateNEW,stateINVAID);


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

        add(TTL, new GridBagConstraints(2, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(5, 1, 5, 1), 0, 0));

        setBorder(BorderFactory.createLoweredBevelBorder());
    }

    private void initListeners() {
        time.addItemListener(e -> {
            TTL.setEnabled(time.isSelected());
        });
        TTL.setEnabled(time.isSelected());
        PanelUtill.initCheckBoxListener(sourseIPCheckBox, Collections.singletonList(ipCombo));
        PanelUtill.initCheckBoxListener(operationCheckBox, Collections.singletonList(opCombo));
        PanelUtill.initCheckBoxListener(sourceMACCheckBox, Collections.singletonList(sMAc));
        List<JToggleButton> statesList = new ArrayList<>();
        statesList.add(stateESTABLISHED);
        statesList.add(stateNEW);
        statesList.add(stateINVAID);
        statesList.add(stateRELATED);
        PanelUtill.initCheckBoxListener(state,statesList);
    }

    @Override
    public UserChoiceDataConsumer gatherData() {
        this.model = SpecialCriteriaModel.Builder()
                .sMac(PanelUtill.getSelectedCriteriaFieldValue(sourceMACCheckBox, sMAc))
                .TTL(PanelUtill.getSelectedCriteriaNumberFromSpinner(time, TTL))
                .state(PanelUtill.getStatesFromToggleButtons(state, stateESTABLISHED, stateNEW, stateINVAID, stateRELATED))
                .build();
        return this.model;
    }
}
