package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.RuleCriteriaModel;

import java.util.EnumMap;

public class ChainCriteriaParameter extends Criteria {

    public ChainCriteriaParameter(RuleCriteriaModel owner){
        super(owner);
        this.paramerers= new EnumMap<>(ParametersCommon.class);
    }

    @Override
    public void addParameter(Enum criteria, String value) {
        try {
            this.paramerers.put(criteria, value);
        }catch (NullPointerException e){
            System.out.println("ChainAddParamFail");
        }
    }
}
