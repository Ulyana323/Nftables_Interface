package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;

import java.util.EnumMap;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersTransportProtocol;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.ModelString;

/**
 * Класс, хранящий параметры транспортного протокола для нового правила со значениями.
 */
public class TransportCriteriaParameter extends Criteria {
    /**
     * .
     */
    public TransportCriteriaParameter() {
        super();
        this.paramerers = new EnumMap<>(ParametersTransportProtocol.class);

    }

    @Override
    public String toString() {
        return ModelString.TRANSPORT.toString();
    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.paramerers.put(criteria, value);
        } catch (NullPointerException e) {
            System.out.println("TransportCriteriAddParamFail");
        }
    }

}
