package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.ModelString;
import ru.selezneva.nftables.Model.criteria.RuleCriteriaModel;

import java.util.EnumMap;

public class VerdictCriteriaParameter extends Criteria {
    public VerdictCriteriaParameter(RuleCriteriaModel owner) {
        super(owner);
        this.paramerers = new EnumMap(ParametersVerdict.class);
    }
    @Override
    public String toString() {
        return ModelString.VERDICT.toString();
    }
    @Override
    public void addParameter(Enum criteria, String value) {
        try {
            this.paramerers.put(criteria, value);
        } catch (NullPointerException e) {
            System.out.println("VerdictCriteriaParameFail");
        }
    }
}
