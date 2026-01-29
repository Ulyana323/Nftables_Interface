package ru.selezneva.nftables.Model.criteria;

import lombok.Builder;
import ru.selezneva.nftables.Controller.Parsing.enums.ConnectionState;
import ru.selezneva.nftables.Model.Criteria;

@Builder
public class SpecialCriteriaModel implements newRuleDataConsumer {
    private String sMAc = "не установлен";
    private ConnectionState state;
    private String TTL = "не установлен";

    public ConnectionState parseState(String state) {
        for (ConnectionState value : ConnectionState.values()) {
            if (value.getName().equals("state")) {
                try {
                    return ConnectionState.valueOf(state);
                } catch (IllegalArgumentException i) {
                    return null;
                }
            }
        }
        return null;
    }

    @Override
    public Criteria createCriteria() {
        return null;
    }
}
