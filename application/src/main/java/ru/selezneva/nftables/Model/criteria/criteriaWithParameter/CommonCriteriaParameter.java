package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;


import ru.selezneva.nftables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.IptableNode;
import ru.selezneva.nftables.Model.ModelString;
import ru.selezneva.nftables.Model.Rule;

import java.util.EnumMap;

public class CommonCriteriaParameter extends Criteria implements IptableNode {
    public CommonCriteriaParameter(Rule owner) {
        super(owner);
        this.paramerers= new EnumMap<>(ParametersCommon.class);

    }
    @Override
   public void addParameter(Enum criteria, String value) {
        try {
            this.paramerers.put(criteria, value);
        }catch (NullPointerException e){
            System.out.println("CommonCriteriAddParamFail");
        }
    }
    @Override
    public String toString() {
        return ModelString.COMMON.toString();
    }


    @Override
    public String render() {
        return null;
    }

    @Override
    public int countNodes() {
        return 0;
    }

    @Override
    public void addChild() {

    }
}
