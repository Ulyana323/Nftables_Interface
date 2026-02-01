package ru.selezneva.nftables.Model.criteria;

import ru.selezneva.nftables.Controller.Parsing.enums.ConnectionState;
import ru.selezneva.nftables.Controller.Parsing.enums.ParametersSpecial;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataConsumer;
import ru.selezneva.nftables.Model.criteriaWithParameter.SpecialCriteriaParameter;

public class SpecialCriteriaModel implements NewRuleDataConsumer {
    private final String sMAc ;
    private final String state;
    private final String TTL;
    private final SpecialCriteriaParameter criteria;

    private SpecialCriteriaModel(Builder b) {
        this.sMAc = b.sMAc;
        this.state = b.state;
        this.TTL = b.TTL;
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
        private String sMAc = "не установлен";
        private String state= "не установлен";
        private String TTL = "не установлен";
        private SpecialCriteriaParameter criteria = new SpecialCriteriaParameter(null);

        public SpecialCriteriaModel build() {
            return new SpecialCriteriaModel(this);
        }

        public Builder sMac(String mac) {
            this.sMAc = mac;
            criteria.addParameter(ParametersSpecial.MAC_SOURCE,sMAc);
            return this;
        }
        public Builder state(String state) {
            this.state = state;
            criteria.addParameter(ParametersSpecial.STATE,state);
            return this;
        }

        public Builder TTL(String ttl) {
            this.TTL = ttl;
            criteria.addParameter(ParametersSpecial.TTL,TTL);
            return this;
        }


    }


}
