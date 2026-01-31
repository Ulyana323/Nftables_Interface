package ru.selezneva.nftables.Model.criteria;

import lombok.Getter;
import ru.selezneva.nftables.Controller.Parsing.enums.ParametersCommon;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataConsumer;
import ru.selezneva.nftables.Model.criteriaWithParameter.CommonCriteriaParameter;
import ru.selezneva.nftables.Model.criteriaWithParameter.Criteria;
import ru.selezneva.nftables.Model.IptableNode;
import ru.selezneva.nftables.RuleCreateController;

import java.io.IOException;
import java.util.List;

@Getter
public class CommonCriteriaModel implements NewRuleDataConsumer {
    private final String table;
    private List<IptableNode> chains;
    private final String sourceIP;
    private final String destIP;
    private final String protocol;
    private final String sourcePort;
    private final String destPort;
    private final String fromInterface;
    private final String toInterface;
    private final boolean fragments;
    private final String chain;
    private final CommonCriteriaParameter criteria;

    public static Builder Builder() {
        return new Builder();
    }

    private CommonCriteriaModel(Builder b) {
        this.sourceIP = b.sourceIP;
        this.destIP = b.destIP;
        this.sourcePort = b.sourcePort;
        this.destPort = b.destPort;
        this.fromInterface = b.fromInterface;
        this.toInterface = b.toInterface;
        this.fragments = b.fragments;
        this.protocol = b.protocol;
        this.table = b.table;
        this.chain=b.chain;
        this.criteria=b.criteria;
    }

    public List<IptableNode> getChains() throws IOException {
        return RuleCreateController.get().getChains();
    }

    @Override
    public Criteria createCriteria() {
        criteria.printParams();
      return criteria;
    }


    public static class Builder {
        private String sourceIP = "не установлен";
        private String destIP = "не установлен";
        private String protocol = "не установлен";
        private String sourcePort = "не установлен";
        private String destPort = "не установлен";
        private String fromInterface = "не установлен";
        private String toInterface = "не установлен";
        private String table = "filter";
        private boolean fragments;
        private  String chain;
        private CommonCriteriaParameter criteria=new CommonCriteriaParameter();

        public CommonCriteriaModel build() {
            return new CommonCriteriaModel(this);
        }

        public Builder sourceIP(String ip) {
            this.sourceIP = ip;
            criteria.addParameter(ParametersCommon.SOURCE_IP,sourceIP);
            return this;
        }

        public  Builder destIP(String ip) {
             this.destIP = ip;
             criteria.addParameter(ParametersCommon.DEST_IP,destIP);
            return this;
        }

        public Builder protocol(String protocol) {
            this.protocol = protocol;
            criteria.addParameter(ParametersCommon.PROTOCOL,protocol);
            return this;
        }

//        public Builder sourcePort(String port) {
//
//            criteria.addParameter(ParametersCommon.);
//            return this;
//        }

//        public Builder destPort(String port) {
//            this.destPort = port;
//            return this;
//        }

        public Builder fromInterface(String fromInterface) {
            this.fromInterface = fromInterface;
            criteria.addParameter(ParametersCommon.IN_INTERFACE,fromInterface);
            return this;
        }

        public Builder toInterface(String toInterface) {
            this.toInterface = toInterface;
            criteria.addParameter(ParametersCommon.OUT_INTERFACE,toInterface);
            return this;
        }

        public  Builder fragments(boolean fragments) {
            this.fragments = fragments;
            if(fragments) {
                this.criteria.addParameter(ParametersCommon.FRAGMENT, "");
            }
            return this;
        }

        public Builder table(String table) {
            this.table = table;
            this.criteria.addParameter(ParametersCommon.TABLE,table);
            return this;
        }

        public Builder chain(String table) {
            this.table = table;
            this.criteria.addParameter(ParametersCommon.CHAIN,table);
            return this;
        }


    }


}
