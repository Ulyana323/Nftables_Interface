package ru.selezneva.nftables.Model.criteria;

import lombok.Builder;
import ru.selezneva.nftables.Controller.Parsing.enums.FlagsTCP;
import ru.selezneva.nftables.Controller.Parsing.enums.ICMPType;
import ru.selezneva.nftables.Controller.Parsing.enums.TransportProtocol;
import ru.selezneva.nftables.Model.Criteria;


import javax.swing.*;
import java.util.LinkedList;
import java.util.List;
@Builder
public class TransportCriteriaModel implements newRuleDataConsumer {
    private List<TransportProtocol> protocols;
    private String sourcePort;
    private String destPort;
    private String sourceRangeFromPort;
    private String sourceRangeToPort;
    private String destRangeFromPort;
    private String destRangeToPort;
    private ICMPType icmpType;
    private List<FlagsTCP> flagsTCP;

    public List<TransportProtocol> parseProtocol(List<JRadioButton> inputProtocols)
    {
        protocols = new LinkedList<>();
        for (JRadioButton protocol : inputProtocols) {
            if(protocol.isSelected()){
                protocols.add(TransportProtocol.valueOf(protocol.getText()));
            }
        }
        return protocols;
    }


    @Override
    public Criteria createCriteria() {
        return null;
    }
}
