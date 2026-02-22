package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersSpecial;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.ModelString;
import ru.selezneva.nftables.Model.criteria.RuleCriteriaModel;

import java.util.EnumMap;

public class SpecialCriteriaParameter extends Criteria {

    public SpecialCriteriaParameter(RuleCriteriaModel owner){
        super(owner);
        this.paramerers= new EnumMap<>(ParametersSpecial.class);

    }
    @Override
    public String toString() {
        return ModelString.SPECIAL.toString();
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
