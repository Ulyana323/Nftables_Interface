package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersRule;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.RuleCriteriaModel;

import java.util.EnumMap;

public class RuleCriteriaParameter extends Criteria {


    public RuleCriteriaParameter(RuleCriteriaModel owner) {
        super(owner);
        this.paramerers = new EnumMap<>(ParametersRule.class);
    }

    @Override
    public void addParameter(Enum criteria, String value) {
        try {
            this.paramerers.put(criteria, value);
        } catch (NullPointerException e) {
            System.out.println("RuleCriteriaAddParamFail");
        }
    }

    public String getParamString() {
        StringBuilder str = new StringBuilder();
        for (ParametersRule value : ParametersRule.values()) {
            if(paramerers.get(value)!=null){
                str.append(paramerers.get(value)).append(" ");
            }
        }
        return String.valueOf(str);
    }
}
