package ru.selezneva.iptables.Model.criteria;

import javax.swing.JRadioButton;

import java.util.LinkedList;
import java.util.List;

import lombok.Getter;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersTransportProtocol;
import ru.selezneva.iptables.Controller.Operations.enums.TransportProtocol;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.TransportCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;


/**
 * Модель параметров транспортных протоколов правила.
 */
@Getter
public final class TransportCriteriaModel implements UserChoiceDataConsumer {
    private final String sourcePort;
    private final String destPort;
    private final String sourceRangePort;
    private final String destRangePort;
    private final String icmpType;
    private final Criteria criteria;
    private List<TransportProtocol> protocols;
    private final String flagsTCP;

    private TransportCriteriaModel(final Builder b) {
        this.sourcePort = b.sourcePort;
        this.destPort = b.destPort;
        this.sourceRangePort = b.sourceRangePort;
        this.destRangePort = b.destRangePort;
        this.icmpType = b.icmpType;
        this.criteria = b.criteria;
        this.flagsTCP = b.flagsTCP;
    }

    /**
     * builder.
     * @return Builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Определить протоколы с кнопок.
     * @param inputProtocols кнопки с протоколами
     * @return список протоколов
     */
    public List<TransportProtocol> parseProtocol(final List<JRadioButton> inputProtocols) {
        protocols = new LinkedList<>();
        for (JRadioButton protocol : inputProtocols) {
            if (protocol.isSelected()) {
                protocols.add(TransportProtocol.valueOf(protocol.getText()));
            }
        }
        return protocols;
    }

    /**
     * Cоздать критерий.
     * @return Criteria
     */
    @Override
    public Criteria createCriteria() {
        criteria.printParams();
        return criteria;
    }

    /**
     * Билдер.
     */
    public static class Builder {
        private boolean tcp;
        private boolean udp;
        private boolean icmp;
        private List<TransportProtocol> protocols;
        private String sourcePort = "не установлен";
        private String destPort = "не установлен";
        private String sourceRangePort = "не установлен";
        private String destRangePort = "не установлен";
        private String icmpType = "не установлен";
        private String flagsTCP = "не установлены";
        private final TransportCriteriaParameter criteria = new TransportCriteriaParameter();

        /**
         * build.
         * @return TransportCriteriaModel
         */
        public TransportCriteriaModel build() {
            return new TransportCriteriaModel(this);
        }

        /**
         * Установить протоколы.
         * @param protocols протоколы
         * @return Builder
         */
        public Builder transportProtocols(final List<TransportProtocol> protocols) {
            this.protocols = protocols;
            setProtocols(protocols);
            return this;
        }

        private void setProtocols(final List<TransportProtocol> p) {
            this.tcp = p.contains(TransportProtocol.tcp);
            this.udp = p.contains(TransportProtocol.udp);
            this.icmp = p.contains(TransportProtocol.icmp);
        }

        /**
         * Установить порт источника TCP/UDP.
         * @param sourcePort порт
         * @return Builder
         */
        public Builder sourcePort(final String sourcePort) {
            this.sourcePort = sourcePort;
            if (tcp) {
                criteria.addParameter(ParametersTransportProtocol.TCP_SOURCE_PORT, sourcePort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.TCP_SOURCE_PORT, "не установлен");
            }
            if (udp) {
                criteria.addParameter(ParametersTransportProtocol.UDP_SOURCE_PORT, sourcePort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.UDP_SOURCE_PORT, "не установлен");
            }
            return this;
        }
        /**
         * Установить порт получателя TCP/UDP.
         * @param destPort порт
         * @return Builder
         */
        public Builder destPort(final String destPort) {
            this.destPort = destPort;
            if (tcp) {
                criteria.addParameter(ParametersTransportProtocol.TCP_DEST_PORT, destPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.TCP_DEST_PORT, "не установлен");
            }
            if (udp) {
                criteria.addParameter(ParametersTransportProtocol.UDP_DEST_PORT, destPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.UDP_DEST_PORT, "не установлен");
            }
            return this;
        }
        /**
         * Установить диапазон портов источника TCP/UDP.
         * @param sPort порт
         * @return Builder
         */
        public Builder sourceRangePort(final String sPort) {
            this.sourceRangePort = sPort;
            if (tcp) {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_SP, sPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_SP, "не установлен");
            }
            if (udp) {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_SP, sPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_SP, "не установлен");
            }
            return this;
        }
        /**
         * Установить диапазон портов назначения TCP/UDP.
         * @param dPort порт
         * @return Builder
         */
        public Builder destRangePort(final String dPort) {
            this.destRangePort = dPort;
            if (tcp) {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_DP, dPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.TCP_MULTUPORT_DP, "не установлен");
            }
            if (udp) {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_DP, dPort);
            } else {
                criteria.addParameter(ParametersTransportProtocol.UDP_MULTUPORT_DP, "не установлен");
            }
            return this;
        }

        /**
         * Установить тип icmp.
         * @param icmpType тип
         * @return Builder
         */
        public Builder icmpType(final String icmpType) {
            this.icmpType = icmpType;
            criteria.addParameter(ParametersTransportProtocol.ICMP_TYPE, icmpType);
            return this;
        }
        /**
         * Установить флаги TCP.
         * @param flags название флага
         * @return Builder
         */
        public Builder flagsTCP(final String flags) {
            this.flagsTCP = flagsTCP;
            criteria.addParameter(ParametersTransportProtocol.TCP_FLAGS, flags);
            return this;
        }


    }
}
