package ru.selezneva.nftables.Model.criteria;

import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.ChainCriteriaWithPatameter;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;

public class ChainCriteriaModel implements UserChoiceDataConsumer {

    private final String table;
    private final String policy;
    private final String chain;

    private ChainCriteriaModel(Builder b) {
        this.table = b.table;
        this.policy = b.policy;
        this.chain = b.chain;

    }

    public static Builder Builder() {
        return new Builder();
    }

    public static class Builder {
        private String table;
        private String policy;
        private String chain;

        ChainCriteriaWithPatameter params = new ChainCriteriaWithPatameter();

        public ChainCriteriaModel build() {
            return new ChainCriteriaModel(this);
        }

    }

    @Override
    public Criteria createCriteria() {
        return null;
    }
}
