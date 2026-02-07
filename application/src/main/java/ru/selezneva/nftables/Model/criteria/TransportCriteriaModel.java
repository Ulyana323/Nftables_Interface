package ru.selezneva.nftables.Model.criteria;

import lombok.Getter;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersTransportProtocol;
import ru.selezneva.nftables.Controller.Operations.enums.TransportProtocol;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.TransportCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;

import javax.swing.*;
import java.util.LinkedList;
import java.util.List;

@Getter
public class TransportCriteriaModel implements UserChoiceDataConsumer {
    private List<TransportProtocol> protocols;
    private final String sourcePort;
    private final String destPort;
    private final String sourceRangePort;
    private final String destRangePort;
    private final String icmpType;
    private String flagsTCP;
    private final TransportCriteriaParameter criteria;
    public static Builder Builder() {
        return new Builder();
    }


    private TransportCriteriaModel(Builder b) {
        this.sourcePort = b.sourcePort;
        this.destPort = b.destPort;
        this.sourceRangePort = b.sourceRangePort;
        this.destRangePort = b.destRangePort;
        this.icmpType = b.icmpType;
        this.criteria = b.criteria;
        this.flagsTCP = b.flagsTCP;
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
        private String flagsTCP = "не установлены";
        private TransportCriteriaParameter criteria = new TransportCriteriaParameter(null);

        public TransportCriteriaModel build() {
            return new TransportCriteriaModel(this);
        }

        public Builder transportProtocols(List<TransportProtocol> protocols) {
            this.protocols = protocols;
            setProtocols(protocols);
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
            } else {
                criteria.addParameter(ParametersTransportProtocol.TCP_SOURCE_PORT, "не установлен");
            }
            if (UDP) {
                criteria.addParameter(ParametersTransportProtocol.UDP_SOURCE_PORT, sourcePort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.UDP_SOURCE_PORT, "не установлен");
            }
            return this;
        }
        public Builder destPort(String destPort) {
            this.destPort = destPort;
            if (TCP) {
                criteria.addParameter(ParametersTransportProtocol.TCP_DEST_PORT, destPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.TCP_DEST_PORT, "не установлен");
            }
            if (UDP) {
                criteria.addParameter(ParametersTransportProtocol.UDP_DEST_PORT, destPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.UDP_DEST_PORT, "не установлен");
            }
            return this;
        }
        public Builder sourceRangePort(String sPort) {
            this.sourceRangePort = sPort;
            if (TCP) {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_SP, sPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_SP, "не установлен");
            }
            if (UDP) {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_SP, sPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_SP, "не установлен");
            }
            return this;
        }
        public Builder destRangePort(String dPort) {
            this.destRangePort = dPort;
            if (TCP) {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_DP, dPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_DP, "не установлен");
            }
            if (UDP) {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_DP, dPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_DP, "не установлен");
            }
            return this;
        }
        public Builder icmpType(String icmpType) {
            this.icmpType = icmpType;
          criteria.addParameter(ParametersTransportProtocol.ICMP_TYPE,icmpType);
            return this;
        }

        public Builder flagsTCP(String flags) {
            this.flagsTCP = flagsTCP;
            criteria.addParameter(ParametersTransportProtocol.TCP_FLAGS, flags);
            return this;
        }


    }
    @Override
    public Criteria createCriteria() {
        criteria.printParams();
        return criteria;
    }
}
