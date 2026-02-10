package ru.selezneva.nftables.Controller.Parsing;

import ru.selezneva.nftables.Controller.CommandExecutor;
import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Controller.Operations.enums.CommandName;
import ru.selezneva.nftables.Controller.Operations.enums.Family;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.nftables.Controller.Operations.enums.TableName;
import ru.selezneva.nftables.Model.Chain;
import ru.selezneva.nftables.Model.IptableNode;
import ru.selezneva.nftables.Model.Rule;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class ChainsParser implements Parser {

    private final int extraSpacesAfterPolicy = 5;
    private final int extraSpacesToRule = 9;
    private List<IptableNode> chains = new LinkedList<>();
    private List<String> rawChains = new LinkedList<>();
    private CommandExecutor commandExecutor;

    @Override
    public List<IptableNode> parse(String... table) {
        commandExecutor = LinuxCommandExecutor.getInstance();
        try {
            commandExecutor.execute("update-alternatives", "--set", "iptables", "/usr/sbin/iptables-nft");
            if (table.length != 0) {
                commandExecutor.execute(Family.IPTABLES.getName(), "-t", table[0], "--list", "-n", "--line-numbers");
            } else {
                commandExecutor.execute(Family.IPTABLES.getName(), CommandName.LIST.getCommand(), "-n", "--line-numbers");
            }
            rawChains = commandExecutor.getLastInputText().stream().filter(x -> !x.isEmpty()).collect(Collectors.toList());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rawChains.size(); i++) {
                TableName tableName = TableName.CUSTOM;
                if (table.length != 0) {
                    tableName = TableName.valueOf(table[0]);
                }
                if (rawChains.get(i).contains("Chain")) {
                    try {
                        sb.append(rawChains.get(i + 1)).append("\n");
                        Chain c = new Chain(rawChains.get(i + 1),
                                ParametersVerdict.valueOf(rawChains.get(i + 3).substring(0, rawChains.get(i + 3).length() - extraSpacesAfterPolicy)),
                                tableName);
                        parseRules(rawChains.subList(i + extraSpacesToRule, rawChains.size() - 1),c);
                        chains.add(c);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        Chain c = new Chain(rawChains.get(i + 1), ParametersVerdict.NO, tableName);
                        parseRules(rawChains.subList(i + extraSpacesToRule, rawChains.size() - 1),c);
                        chains.add(c);
                    }
                }
            }
            System.out.println(sb);
//            for (IptableNode chain : chains) {
//                System.out.println(chain.render());
//            }

        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return chains;
    }

    private void parseRules(List<String> subList,Chain c) {
        int curNum = 1;

        for (int i = 0; i < subList.size(); i++) {
            String str = subList.get(i);
            if (str.contains("Chain")) {
                return;
            }
            if (str.equals("\n" + curNum)) {
                Rule rule = new Rule();
                rule.setNum(String.valueOf(str));
                rule.setTarget(subList.get(i + 1));
                rule.setProt(subList.get(i + 2));
                rule.setOpt(subList.get(i + 3));
                rule.setSource(subList.get(i + 4));
                rule.setDestination(subList.get(i + 5));
                c.addSimpleRule(rule);
                curNum++;
            }
        }
    }

}
