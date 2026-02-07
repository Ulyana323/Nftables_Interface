package ru.selezneva.nftables.Model.criteria;

import lombok.Getter;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.VerdictCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;


@Getter
public class VerdictCriteriaModel implements UserChoiceDataConsumer {
    private final String target;
    private final String toChain;
    private final String log_prefix;
    private final String log_level;
    private final VerdictCriteriaParameter criteria;


    private VerdictCriteriaModel(Builder b) {
        this.target = b.target;
        this.toChain = b.toChain;
        this.log_level = b.log_level;
        this.log_prefix = b.log_prefix;
        this.criteria = b.criteria;
    }


    @Override
    public Criteria createCriteria() {
        criteria.printParams();
        return criteria;
    }

    public static Builder Builder() {
        return new Builder();
    }

    public static class Builder {
        private String target = "не установлена";
        private String toChain = "не установлена";
        private String log_prefix = "не установлен";
        private String log_level = "не установлен";
        private VerdictCriteriaParameter criteria = new VerdictCriteriaParameter(null);

        public VerdictCriteriaModel build() {
            return new VerdictCriteriaModel(this);
        }

        public Builder target(String target) {
            this.target = target;
            switch (target) {
                case "ACCEPT": {
                    criteria.addParameter(ParametersVerdict.ACCEPT, "");
                    criteria.addParameter(ParametersVerdict.TARGET,"принять");
                    break;
                }
                case "DROP": {
                    criteria.addParameter(ParametersVerdict.DROP, "");
                    criteria.addParameter(ParametersVerdict.TARGET,"отбросить");
                    break;
                }
                case "REJECT": {
                    criteria.addParameter(ParametersVerdict.REJECT, "");
                    criteria.addParameter(ParametersVerdict.TARGET,"не принимать");
                    break;
                }
                case "JUMP": {
                    criteria.addParameter(ParametersVerdict.JUMP_TO_CHAIN, toChain);
                    criteria.addParameter(ParametersVerdict.TARGET,"переход к цепочке");
                    break;
                }
                case "LOG": {
                    criteria.addParameter(ParametersVerdict.LOG, "");
                    criteria.addParameter(ParametersVerdict.TARGET,"логировать");
                    break;
                }
                default:{
                    criteria.addParameter(ParametersVerdict.TARGET,"в соответствии с политикой цепочки");
                    break;
                }
            }
            return this;
        }

        public Builder toChain(String chain) {
            this.toChain = chain;
            criteria.addParameter(ParametersVerdict.JUMP_TO_CHAIN, chain);
            return this;
        }

        public Builder log_prefix(String log_prefix) {
            this.log_prefix = log_prefix;
            criteria.addParameter(ParametersVerdict.LOG_PREFIX, log_prefix);
            return this;
        }

        public Builder log_level(String log_level) {
            this.log_level = log_level;
            criteria.addParameter(ParametersVerdict.LOG_LEVEL, log_level);
            return this;
        }
    }


}
