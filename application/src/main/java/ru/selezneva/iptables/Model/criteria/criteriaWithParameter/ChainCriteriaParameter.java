package ru.selezneva.iptables.Model.criteria.criteriaWithParameter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.iptables.Model.Criteria;

import java.util.EnumMap;

/**
 * Класс, хранящий параметры цепочки со значениями.
 */
public class ChainCriteriaParameter extends Criteria {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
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
            logger.error("ChainAddParamFail");
        }
    }
}
