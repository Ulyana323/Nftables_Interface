package ru.selezneva.iptables.Model.criteria.criteriaWithParameter;

import java.util.EnumMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.ModelString;

/**
 * Класс, хранящий параметры действия для нового правила со значениями.
 */
public class VerdictCriteriaParameter extends Criteria {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    /**
     * .
     */
    public VerdictCriteriaParameter() {
        super();
       setParamerers(new EnumMap(ParametersVerdict.class));
    }

    @Override
    public String toString() {
        return ModelString.VERDICT.toString();
    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.getParamerers().put(criteria, value);
        } catch (NullPointerException e) {
            logger.error("VerdictCriteriaParameFail");
        }
    }
}
