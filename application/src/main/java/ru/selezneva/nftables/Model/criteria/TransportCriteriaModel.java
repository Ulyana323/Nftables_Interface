package ru.selezneva.nftables.Model.criteria;

import ru.selezneva.nftables.Controller.Parsing.enums.ParametersTransportProtocol;
import ru.selezneva.nftables.Controller.Parsing.enums.TransportProtocol;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataConsumer;
import ru.selezneva.nftables.Model.criteriaWithParameter.Criteria;
import ru.selezneva.nftables.Model.criteriaWithParameter.TransportCriteriaParameter;

import javax.swing.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class TransportCriteriaModel implements NewRuleDataConsumer {
    private List<TransportProtocol> protocols;
    private final String sourcePort;
    private final String destPort;
    private final String sourceRangePort;
    private final String destRangePort;
    private final String icmpType;
    private List<String> flagsTCP;
    private final TransportCriteriaParameter criteria;
    public static Builder builder() {
        return new Builder();
    }

    private TransportCriteriaModel(Builder b) {
        this.sourcePort = b.sourcePort;
        this.destPort = b.destPort;
        this.sourceRangePort = b.sourceRangePort;
        this.destRangePort = b.destRangePort;
        this.icmpType = b.icmpType;
        this.criteria = b.criteria;
    }

    public List<TransportProtocol> parseProtocol(List<JRadioButton> inputProtocols) {
        protocols = new LinkedList<>();
        for (JRadioButton protocol : inputProtocols) {
            if (protocol.isSelected()) {
                protocols.add(TransportProtocol.valueOf(protocol.getText()));
            }
        }
        return protocols;
    }

    public static class Builder {
        private boolean TCP;
        private boolean UDP;
        private boolean ICMP;
        private List<TransportProtocol> protocols;
        private String sourcePort = "не установлен";
        private String destPort = "не установлен";
        private String sourceRangePort = "не установлен";
        private String destRangePort = "не установлен";
        private String icmpType = "не установлен";
        private List<String> flagsTCP = new ArrayList<>();
        private TransportCriteriaParameter criteria = new TransportCriteriaParameter();

        public TransportCriteriaModel build() {
            return new TransportCriteriaModel(this);
        }

        public Builder transportProtocols(List<TransportProtocol> protocols) {
            this.protocols = protocols;
            setProtocols(protocols);
            //   criteria.addParameter(ParametersTransportProtocol.);
            return this;
        }

        private void setProtocols(List<TransportProtocol> p) {
            this.TCP = p.contains(TransportProtocol.tcp);
            this.UDP = p.contains(TransportProtocol.udp);
            this.ICMP = p.contains(TransportProtocol.icmp);
        }

        public Builder sourcePort(String sourcePort) {
            this.sourcePort = sourcePort;
            if (TCP) {
                criteria.addParameter(ParametersTransportProtocol.TCP_SOURCE_PORT, sourcePort);
            }
            if (UDP) {
                criteria.addParameter(ParametersTransportProtocol.UDP_SOURCE_PORT, sourcePort);
            }
            return this;
        }
        public Builder destPort(String destPort) {
            this.destPort = destPort;
            if (TCP) {
                criteria.addParameter(ParametersTransportProtocol.TCP_DEST_PORT, destPort);
            }
            if (UDP) {
                criteria.addParameter(ParametersTransportProtocol.UDP_DEST_PORT, destPort);
            }
            return this;
        }
        public Builder sourceRangePort(String sPort) {
            this.sourceRangePort = sPort;
            if (TCP) {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_SP, sPort);
            }
            if (UDP) {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_SP, sPort);
            }
            return this;
        }
        public Builder destRangePort(String dPort) {
            this.destRangePort = dPort;
            if (TCP) {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_DP, dPort);
            }
            if (UDP) {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_DP, dPort);
            }
            return this;
        }
        public Builder icmpType(String icmpType) {
            this.icmpType = icmpType;
          criteria.addParameter(ParametersTransportProtocol.ICMP_TYPE,icmpType);
            return this;
        }

        public Builder flagsTCP(List<String> flagsTCP) {
            this.flagsTCP = flagsTCP;
            StringBuilder flags= new StringBuilder();
            for (String s : flagsTCP) {
                flags.append(s).append(",");
            }
            criteria.addParameter(ParametersTransportProtocol.TCP_FLAGS,flags.toString());
            return this;
        }


    }
    @Override
    public Criteria createCriteria() {
        criteria.printParams();
        return criteria;
    }
}
