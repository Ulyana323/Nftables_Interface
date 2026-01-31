package ru.selezneva.nftables.Model.criteriaWithParameter;

import ru.selezneva.nftables.Controller.Parsing.enums.ParametersTransportProtocol;

import java.util.EnumMap;

public class TransportCriteriaParameter extends Criteria{

    public TransportCriteriaParameter(){
        super(null);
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
