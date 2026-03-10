package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.nftables.Model.Criteria;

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
        this.paramerers = new EnumMap<>(ParametersCommon.class);
    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.paramerers.put(criteria, value);
        } catch (NullPointerException e) {
            System.out.println("ChainAddParamFail");
        }
    }
}
