package ru.selezneva.nftables.Model.criteriaWithParameter;

import ru.selezneva.nftables.Controller.Parsing.enums.ParametersTransportProtocol;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.Rule;

import java.util.EnumMap;

public class TransportCriteriaParameter extends Criteria {

    public TransportCriteriaParameter(Rule owner){
        super(owner);
        this.paramerers= new EnumMap<>(ParametersTransportProtocol.class);

    }
    @Override
    public void addParameter(Enum criteria, String value) {
        try {
            this.paramerers.put(criteria, value);
        }catch (NullPointerException e){
            System.out.println("TransportCriteriAddParamFail");
        }
    }

}
