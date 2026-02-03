package ru.selezneva.nftables.Model;

import ru.selezneva.nftables.Controller.Operations.enums.ChainName;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;

import java.util.List;

public class Rule {
    private final int num;
    private final ChainName chain;
    private final List<Criteria> criteriaList;
    private final ParametersVerdict target;

    private Rule(Builder b)
    {
        this.num=b.num;
        this.chain=b.chain;
        this.criteriaList=b.criteriaList;
        this.target=b.target;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private int num;
        private ChainName chain;
        private List<Criteria> criteriaList;
        private ParametersVerdict target;

        Builder number(int num) {
            this.num = num;
            return this;
        }

        Builder chain(ChainName chainName) {
            this.chain = chainName;
            return this;
        }

        Builder addCriteria(Criteria criteria) {
            criteriaList.add(criteria);
            return this;
        }

        Builder target(ParametersVerdict target) {
            this.target = target;
            return this;
        }

        Rule build() {
            return new Rule(this);
        }

    }
}

