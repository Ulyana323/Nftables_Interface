package ru.selezneva.nftables.View.model;

import lombok.Getter;
import ru.selezneva.nftables.Controller.MainController;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersRule;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.nftables.Model.Chain;
import ru.selezneva.nftables.Model.IptableNode;
import ru.selezneva.nftables.Model.criteria.RuleCriteriaModel;

import javax.swing.table.DefaultTableModel;
import java.util.Vector;

public class RuleListModel extends DefaultTableModel {
    Vector<RuleCriteriaModel> rules = new Vector<>();
    @Getter
    Vector<String> columnNames = new Vector<>();
    Vector<Vector<String>> dataVector = new Vector<>();

    @Override
    public void removeRow(int row) {
        super.removeRow(row);
    }

    public RuleListModel() {
        super();
        initChains();
        super.setDataVector(dataVector, columnNames);
    }


    private void initChains() {

        columnNames.add("Номер");
        columnNames.add("Таблица");
        columnNames.add("Цепочка");
        columnNames.add("Критерии");
        columnNames.add("Вердикт");


        for (IptableNode chain : MainController.get().getCurrentChoiceChains()) {
            Chain c = (Chain) chain;
            for (RuleCriteriaModel rule : ((Chain) chain).getRuleList()) {
                rules.add(rule);
            }
        }
        for (RuleCriteriaModel rule : rules) {
            Vector<String> v = new Vector<>();
            v.add(rule.getNum());
            v.add(rule.getTable().name());
            v.add(rule.getChain());
            v.add(rule.getCriteriaInString());
            v.add(rule.getTarget().equals(ParametersVerdict.NO) ? rule.getCriteria().getParameterValue(ParametersRule.TARGET).toString() : rule.getTarget().name());
            dataVector.add(v);
        }
    }


    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
}
