package ru.selezneva.nftables.Model;

import lombok.Getter;
import lombok.Setter;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.nftables.Controller.Operations.enums.TableName;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@Getter
@Setter
public class Chain implements IptableNode {
    private final String chainName;

    private final List<Rule> ruleList = new ArrayList<>();
    private final TableName tableName;
    private final ParametersVerdict politics;


    public Chain(String chainName, ParametersVerdict politics, TableName tableName) {
        this.chainName = chainName;
        this.tableName = tableName;
        this.politics = politics;
    }

    public void addSimpleRule(Rule rule) {
        ruleList.add(rule);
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
