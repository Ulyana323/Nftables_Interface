package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import ru.selezneva.nftables.Model.criteria.SpecialCriteriaModel;
import ru.selezneva.nftables.Model.criteria.newRuleDataConsumer;
import ru.selezneva.nftables.Model.criteria.newRuleDataSupplier;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.PanelUtill;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class SpecialCriteriaPanel extends BasePanel implements newRuleDataSupplier {
    private SpecialCriteriaModel model;
    JTextField sMAc = new JFormattedTextField(new MaskFormatter("##:##:##:##:##:##"));
    JComboBox<String> opCombo = new JComboBox<>();
    JComboBox<String> ipCombo = new JComboBox<>();
    JCheckBox sourceMACCheckBox = new JCheckBox("MAC адрес источника:");
    JCheckBox destMACCheckBox = new JCheckBox("MAC адрес назначения:");
    JCheckBox operationCheckBox = new JCheckBox("Операция");
    JCheckBox sourseIPCheckBox = new JCheckBox("IP отправителя");

    java.util.List<JCheckBox> stateCheck = new LinkedList<>();

    JTextField TTL = new JTextField(10);
    JCheckBox state = new JCheckBox("Состояние:");
    JCheckBox time = new JCheckBox("Время жизни:");
    private String[] states = {" Установленное (established)", "Новое (new)", "Cвязанное (related)", "Неккоректное (invalid)"};

    public SpecialCriteriaPanel() throws ParseException {
        initView();
        initListeners();
    }

    private void initView() {
        setLayout(new GridBagLayout());

        add(sourceMACCheckBox, new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 0));
        sMAc.setColumns(20);
        add(sMAc, new GridBagConstraints(2, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 0));
        add(state, new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 0));
        JPanel statesPanel = new JPanel();
        statesPanel.setLayout(new BoxLayout(statesPanel, BoxLayout.Y_AXIS));
        for (String stateName : states) {
            JCheckBox cb = new JCheckBox(stateName);
            stateCheck.add(cb);
            state.addItemListener(e -> {
                boolean enabled = state.isSelected();
                cb.setEnabled(enabled);
                if (!enabled) cb.setSelected(false);
            });
            cb.setEnabled(state.isSelected());
        }
        add(statesPanel, new GridBagConstraints(2, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 0));
        add(time, new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 0));
        add(TTL, new GridBagConstraints(2, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(3, 1, 3, 1), 0, 0));
        setBorder(BorderFactory.createTitledBorder("Явные критерии"));
    }

    private void initListeners() {
        time.addItemListener(e -> {
            TTL.setEnabled(time.isSelected());
        });
        TTL.setEnabled(time.isSelected());
        PanelUtill.initCheckBoxlistener(sourseIPCheckBox, Collections.singletonList(ipCombo));
        PanelUtill.initCheckBoxlistener(operationCheckBox, Collections.singletonList(opCombo));
        PanelUtill.initCheckBoxlistener(sourceMACCheckBox, Collections.singletonList(sMAc));
    }

    private void gatherValues(){
        this.model=SpecialCriteriaModel.builder()
                .sMAc(PanelUtill.getSelectedCriteriaFieldValue(sourceMACCheckBox,sMAc))
                .TTL(PanelUtill.getSelectedCriteriaFieldValue(time,TTL))
                .state(model.parseState(stateCheck.stream().filter(AbstractButton::isSelected).findFirst().orElse(null).getText()))
                .build();

    }

    @Override
    public newRuleDataConsumer gatherDataOfNewRule() {
        this.model=SpecialCriteriaModel.builder()
                .sMAc(PanelUtill.getSelectedCriteriaFieldValue(sourceMACCheckBox,sMAc))
                .TTL(PanelUtill.getSelectedCriteriaFieldValue(time,TTL))
                .state(model.parseState(stateCheck.stream().filter(AbstractButton::isSelected).findFirst().orElse(null).getText()))
                .build();
        return this.model;
    }
}
