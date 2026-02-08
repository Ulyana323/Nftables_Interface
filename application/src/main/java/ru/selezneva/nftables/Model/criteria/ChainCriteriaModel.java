package ru.selezneva.nftables.Model.criteria;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.ChainCriteriaWithParameter;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;

public class ChainCriteriaModel implements UserChoiceDataConsumer {

    private final String table;
    private final String policy;
    private final String chain;
    private final ChainCriteriaWithParameter criteria;

    private ChainCriteriaModel(Builder b) {
        this.table = b.table;
        this.policy = b.policy;
        this.chain = b.chain;
        this.criteria=b.params;

    }

    public static Builder Builder() {
        return new Builder();
    }

    public static class Builder {
        private String table;
        private String policy;
        private String chain;

        ChainCriteriaWithParameter params = new ChainCriteriaWithParameter(null);

        public ChainCriteriaModel build() {
            return new ChainCriteriaModel(this);
        }

        public Builder table(String table){
            this.table=table;
            params.addParameter(ParametersCommon.TABLE,table);
            return this;
        }
        public Builder chain(String chain){
            this.chain=chain;
            params.addParameter(ParametersCommon.CHAIN,chain);
            return this;
        }
        public Builder policy(String policy){
            this.policy=policy;
            params.addParameter(ParametersCommon.POLICY,policy);
            return this;
        }

    }

    @Override
    public Criteria createCriteria() {
        return criteria;
    }
}
