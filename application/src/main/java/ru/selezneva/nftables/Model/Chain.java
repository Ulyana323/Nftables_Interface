package ru.selezneva.nftables.Model;

import ru.selezneva.nftables.Parsing.enums.ChainName;
import ru.selezneva.nftables.Parsing.enums.Politics;
import ru.selezneva.nftables.Parsing.enums.TableName;

import java.util.List;
import java.util.Map;

public class Chain {
    private final ChainName chainName;
    private final Map<Integer,Rule> ruleList;
    private final TableName tableName;
    private final Politics politics;


    public Chain(ChainName chainName, Map<Integer, Rule> ruleList, TableName tableName, Politics politics) {
        this.chainName = chainName;
        this.ruleList = ruleList;
        this.tableName = tableName;
        this.politics = politics;
    }
}
