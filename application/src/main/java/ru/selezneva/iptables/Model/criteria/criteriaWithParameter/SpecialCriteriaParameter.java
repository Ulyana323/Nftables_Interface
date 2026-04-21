package ru.selezneva.iptables.Model.criteria.criteriaWithParameter;

import java.util.EnumMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersSpecial;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.ModelString;

/**
 * Класс, хранящий параметры специальных критериев для нового правила со значениями.
 */
public class SpecialCriteriaParameter extends Criteria {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    /**
     * .
     */
    public SpecialCriteriaParameter() {
        super();
        setParamerers(new EnumMap<>(ParametersSpecial.class));

    }

    @Override
    public String toString() {
        return ModelString.SPECIAL.toString();
    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.getParamerers().put(criteria, value);
        } catch (NullPointerException e) {
           logger.error("SpecialCriteriAddParamFail");
        }
    }
}
