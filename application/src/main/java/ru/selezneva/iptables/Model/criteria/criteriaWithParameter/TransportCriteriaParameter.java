package ru.selezneva.iptables.Model.criteria.criteriaWithParameter;

import java.util.EnumMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersTransportProtocol;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.ModelString;

/**
 * Класс, хранящий параметры транспортного протокола для нового правила со значениями.
 */
public class TransportCriteriaParameter extends Criteria {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    /**
     * .
     */
    public TransportCriteriaParameter() {
        super();
        setParamerers(new EnumMap<>(ParametersTransportProtocol.class));

    }

    @Override
    public String toString() {
        return ModelString.TRANSPORT.toString();
    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.getParamerers().put(criteria, value);
        } catch (NullPointerException e) {
            logger.error("TransportCriteriAddParamFail");
        }
    }

}
