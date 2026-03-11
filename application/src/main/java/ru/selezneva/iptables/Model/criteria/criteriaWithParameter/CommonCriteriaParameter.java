package ru.selezneva.iptables.Model.criteria.criteriaWithParameter;

import java.util.EnumMap;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.ModelString;

/**
 * Класс, хранящий общие параметры со значениями.
 */
public class CommonCriteriaParameter extends Criteria {
    /**
     * .
     */
    public CommonCriteriaParameter() {
        super();
        setParamerers(new EnumMap<>(ParametersCommon.class));

    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.getParamerers().put(criteria, value);
        } catch (NullPointerException e) {
            System.out.println("CommonCriteriAddParamFail");
        }
    }

    @Override
    public String toString() {
        return ModelString.COMMON.toString();
    }

}
