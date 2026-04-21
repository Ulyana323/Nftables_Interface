package ru.selezneva.iptables.Model.criteria.criteriaWithParameter;

import java.util.EnumMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersRule;
import ru.selezneva.iptables.Model.Criteria;


/**
 * Класс, хранящий параметры цепочки со значениями.
 */
public class RuleCriteriaParameter extends Criteria {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    /**
     * .
     */
    public RuleCriteriaParameter() {
        super();
        setParamerers(new EnumMap<>(ParametersRule.class));
    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.getParamerers().put(criteria, value);
        } catch (NullPointerException e) {
           logger.error("RuleCriteriaAddParamFail");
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
            if (getParamerers().get(value) != null) {
                str.append(getParamerers().get(value)).append(" ");
            }
        }
        return String.valueOf(str);
    }
}
