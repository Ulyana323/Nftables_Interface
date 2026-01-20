package ru.selezneva.nftables.Parsing;

import ru.selezneva.nftables.Parsing.enums.Family;
import ru.selezneva.nftables.Parsing.enums.TableNames;
import ru.selezneva.nftables.Parsing.enums.Target;

public class Rule {
    private final Family family;
    private final TableNames table;
    private final Target verdict;

    public Rule(Family family, TableNames table, Target verdict) {
        this.family = family;
        this.table = table;
        this.verdict = verdict;
    }
}
