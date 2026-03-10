package ru.selezneva.iptables.Model;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.iptables.Controller.Operations.enums.TableName;
import ru.selezneva.iptables.Model.criteria.RuleCriteriaModel;


/**
 * Сущность цепочки.
 */
@Getter
@Setter
public class Chain implements IptableNode {
    private final String chainName;
    private final List<RuleCriteriaModel> ruleList = new ArrayList<>();
    private final TableName tableName;
    private final ParametersVerdict politics;

    /**
     * Конструктор.
     *
     * @param chainName имя цепочки
     * @param politics  политика по умолчанию
     * @param tableName имя таблицы
     */
    public Chain(final String chainName, final ParametersVerdict politics, final TableName tableName) {
        this.chainName = chainName;
        this.tableName = tableName;
        this.politics = politics;
    }

    /**
     * Добавить правила в список правил цепочки.
     *
     * @param rule правило с критериями
     */
    public void addSimpleRule(final RuleCriteriaModel rule) {
        ruleList.add(rule);
    }

}
