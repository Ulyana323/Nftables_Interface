package ru.selezneva.iptables.View.model;

import lombok.Getter;
import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersRule;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.iptables.Model.Chain;
import ru.selezneva.iptables.Model.IptableNode;
import ru.selezneva.iptables.Model.criteria.RuleCriteriaModel;

import javax.swing.table.DefaultTableModel;
import java.util.Vector;

/**
 * Модель для заполнения таблицы со списком правил
 */
public class RuleListModel extends DefaultTableModel {
    private final Vector<RuleCriteriaModel> rules = new Vector<>();
    @Getter
    private final Vector<String> columnNames = new Vector<>();
    private final Vector<Vector<String>> dataVector = new Vector<>();

    /**
     * Конструктор
     */
    public RuleListModel() {
        super();
        initChains();
        super.setDataVector(dataVector, columnNames);
    }

    @Override
    public void removeRow(final int row) {
        super.removeRow(row);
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
            v.add(rule.getTarget().equals(ParametersVerdict.NO)
                    ? rule.getCriteria().getParameterValue(ParametersRule.TARGET).toString()
                    : rule.getTarget().name());
            dataVector.add(v);
        }
    }

    @Override
    public boolean isCellEditable(final int row, final int column) {
        return false;
    }
}
