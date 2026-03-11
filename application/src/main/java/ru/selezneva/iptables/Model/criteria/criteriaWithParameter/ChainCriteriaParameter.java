package ru.selezneva.iptables.Model.criteria.criteriaWithParameter;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.iptables.Model.Criteria;

import java.util.EnumMap;

/**
 * Класс, хранящий параметры цепочки со значениями.
 */
public class ChainCriteriaParameter extends Criteria {
    /**
     * .
     */
    public ChainCriteriaParameter() {
        super();
        setParamerers(new EnumMap<>(ParametersCommon.class));
    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.getParamerers().put(criteria, value);
        } catch (NullPointerException e) {
            System.out.println("ChainAddParamFail");
        }
    }
}
