package ru.selezneva.iptables.Model.criteria;

import lombok.Getter;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersSpecial;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.SpecialCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;

@Getter
public class SpecialCriteriaModel implements UserChoiceDataConsumer {
    private final String sMAc;
    private final String state;
    private final String TTL;
    private final Criteria criteria;

    private SpecialCriteriaModel(Builder b) {
        this.sMAc = b.sMAc;
        this.state = b.state;
        this.TTL = b.TTL;
        this.criteria = b.criteria;
    }

    public static Builder Builder() {
        return new Builder();
    }

    @Override
    public Criteria createCriteria() {
        criteria.printParams();
        return criteria;
    }

    public static class Builder {
        private String sMAc = "не установлен";
        private String state = "не установлен";
        private String TTL = "не установлен";
        private final SpecialCriteriaParameter criteria = new SpecialCriteriaParameter();

        public SpecialCriteriaModel build() {
            return new SpecialCriteriaModel(this);
        }

        public Builder sMac(String mac) {
            this.sMAc = mac;
            criteria.addParameter(ParametersSpecial.MAC_SOURCE, sMAc);
            return this;
        }

        public Builder state(String state) {
            this.state = state;
            criteria.addParameter(ParametersSpecial.STATE, state);
            return this;
        }

        public Builder TTL(String ttl) {
            this.TTL = ttl;
            criteria.addParameter(ParametersSpecial.TTL, TTL);
            return this;
        }


    }


}
