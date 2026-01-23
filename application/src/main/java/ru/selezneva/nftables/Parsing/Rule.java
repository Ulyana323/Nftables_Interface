package ru.selezneva.nftables.Parsing;

import ru.selezneva.nftables.Parsing.enums.Family;
import ru.selezneva.nftables.Parsing.enums.TableName;
import ru.selezneva.nftables.Parsing.enums.Target;

public class Rule {
    private final Family family;
    private final TableName table;
    private final Target verdict;

    public Rule(Family family, TableName table, Target verdict) {
        this.family = family;
        this.table = table;
        this.verdict = verdict;
    }
}
