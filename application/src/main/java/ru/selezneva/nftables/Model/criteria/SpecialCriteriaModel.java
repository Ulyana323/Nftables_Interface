package ru.selezneva.nftables.Model.criteria;

import lombok.Builder;
import ru.selezneva.nftables.Controller.Parsing.enums.ConnectionState;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataConsumer;
import ru.selezneva.nftables.Model.criteriaWithParameter.Criteria;

@Builder
public class SpecialCriteriaModel implements NewRuleDataConsumer {
    private final String sMAc = "не установлен";
    private final ConnectionState state;
    private final String TTL = "не установлен";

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
