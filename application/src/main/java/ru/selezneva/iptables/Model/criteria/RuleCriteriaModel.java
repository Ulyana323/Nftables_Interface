package ru.selezneva.iptables.Model.criteria;

import lombok.Data;
import lombok.Setter;
import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersRule;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.iptables.Controller.Operations.enums.TableName;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.IptableNode;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.RuleCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;

import java.util.List;

@Data
@Setter
public class RuleCriteriaModel implements UserChoiceDataConsumer {
    private final String num;
    private final ParametersVerdict target;
    private final String prot;
    private final String opt;
    private final String source;
    private final String destination;
    private final String optional;
    private final String chain;
    private final TableName table;
    private final Criteria criteria;

    private RuleCriteriaModel(Builder b) {
        this.num = b.num;
        this.target = b.target;
        this.prot = b.prot;
        this.opt = b.opt;
        this.source = b.source;
        this.destination = b.destination;
        this.optional = b.optional;
        this.chain = b.chain;
        this.table = b.table;
        this.criteria = b.criteria;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getCriteriaInString() {
        return ((RuleCriteriaParameter) criteria).getParamString();
    }

    public List<IptableNode> getChains() {
        return MainController.get().getChains();
    }

    @Override
    public Criteria createCriteria() {
        return criteria;
    }

    public static class Builder {
        private final RuleCriteriaParameter criteria = new RuleCriteriaParameter();
        private String num;
        private ParametersVerdict target;
        private String prot;
        private String opt;
        private String source;
        private String destination;
        private String optional;
        private String chain;
        private TableName table;

        public Builder number(String num) {
            this.num = num;
            criteria.addParameter(ParametersRule.NUM, num);
            return this;
        }

        public Builder chain(String chainName) {
            this.chain = chainName;
            criteria.addParameter(ParametersRule.CHAIN, chainName);
            return this;
        }

        public Builder prot(String prot) {
            this.prot = prot;
            criteria.addParameter(ParametersRule.PROT, prot);
            return this;
        }

        public Builder opt(String opt) {
            this.opt = opt;
            criteria.addParameter(ParametersRule.OPT, opt);
            return this;
        }

        public Builder source(String source) {
            this.source = source;
            criteria.addParameter(ParametersRule.SOURCE, source);
            return this;
        }

        public Builder destination(String destination) {
            this.destination = destination;
            criteria.addParameter(ParametersRule.DESTINATION, destination);
            return this;
        }

        public Builder optional(String optional) {
            this.optional = optional;
            criteria.addParameter(ParametersRule.OPTIONAL, optional);
            return this;
        }

        public Builder table(TableName tablename) {
            this.table = tablename;
            criteria.addParameter(ParametersRule.TABLE, tablename.getName());
            return this;
        }


        public Builder target(String target) {
            for (ParametersVerdict verdict : ParametersVerdict.values()) {
                if (verdict.name().equals(target)) {
                    this.target = verdict;
                    criteria.addParameter(ParametersRule.TARGET, target);
                }
            }
            if (this.target == null) {
                this.target = ParametersVerdict.NO;
                criteria.addParameter(ParametersRule.TARGET, target);
            }
            return this;
        }

        public RuleCriteriaModel build() {
            return new RuleCriteriaModel(this);
        }

    }
}

