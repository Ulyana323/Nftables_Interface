package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;

import java.util.EnumMap;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.ModelString;

/**
 * Класс, хранящий общие параметры со значениями.
 */
public class CommonCriteriaParameter extends Criteria {
    /**
     * .
     */
    public CommonCriteriaParameter() {
        super();
        this.paramerers = new EnumMap<>(ParametersCommon.class);

    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.paramerers.put(criteria, value);
        } catch (NullPointerException e) {
            System.out.println("CommonCriteriAddParamFail");
        }
    }

    @Override
    public String toString() {
        return ModelString.COMMON.toString();
    }

}
