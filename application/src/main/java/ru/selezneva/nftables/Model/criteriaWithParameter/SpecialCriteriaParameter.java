package ru.selezneva.nftables.Model.criteriaWithParameter;

import ru.selezneva.nftables.Controller.Parsing.enums.ParametersSpecial;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.Rule;

import java.util.EnumMap;

public class SpecialCriteriaParameter extends Criteria {

    public SpecialCriteriaParameter(Rule owner){
        super(owner);
        this.paramerers= new EnumMap<>(ParametersSpecial.class);

    }
    @Override
    public void addParameter(Enum criteria, String value) {
        try {
            this.paramerers.put(criteria, value);
        }catch (NullPointerException e){
            System.out.println("SpecialCriteriAddParamFail");
        }
    }
}
