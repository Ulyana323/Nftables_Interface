package ru.selezneva.nftables.Model;

import lombok.Getter;
import ru.selezneva.nftables.Controller.Operations.enums.TableName;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;

import java.util.Map;
@Getter
public class Chain implements IptableNode {
    private final String chainName;
    private Map<Integer, Rule> ruleList;
    private TableName tableName;
    private final ParametersVerdict politics;


    public Chain(String chainName, ParametersVerdict politics) {
        this.chainName = chainName;
        // this.ruleList = ruleList;
        //  this.tableName = tableName;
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
