package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;

import java.util.EnumMap;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersRule;
import ru.selezneva.nftables.Model.Criteria;


/**
 * Класс, хранящий параметры цепочки со значениями.
 */
public class RuleCriteriaParameter extends Criteria {

    /**
     * .
     */
    public RuleCriteriaParameter() {
        super();
        this.paramerers = new EnumMap<>(ParametersRule.class);
    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.paramerers.put(criteria, value);
        } catch (NullPointerException e) {
            System.out.println("RuleCriteriaAddParamFail");
        }
    }

    /**
     * Получить значения параметров правила одной строкой.
     *
     * @return строка параметров
     */
    public String getParamString() {
        StringBuilder str = new StringBuilder();
        for (ParametersRule value : ParametersRule.values()) {
            if (paramerers.get(value) != null) {
                str.append(paramerers.get(value)).append(" ");
            }
        }
        return String.valueOf(str);
    }
}
