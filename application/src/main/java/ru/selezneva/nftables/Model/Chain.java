package ru.selezneva.nftables.Model;

import lombok.Getter;
import lombok.Setter;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.nftables.Controller.Operations.enums.TableName;

import java.util.Map;

@Getter
@Setter
public class Chain implements IptableNode {
    private final String chainName;
    private Map<Integer, Rule> ruleList;
    private final TableName tableName;
    private final ParametersVerdict politics;


    public Chain(String chainName, ParametersVerdict politics, TableName tableName) {
        this.chainName = chainName;
        this.tableName = tableName;
        // this.ruleList = ruleList;
        this.politics = politics;
    }

    @Override
    public String render() {
        return chainName + " " + politics.name();
    }

    @Override
    public int countNodes() {
        return 0;
    }

    @Override
    public void addChild() {

    }
}
