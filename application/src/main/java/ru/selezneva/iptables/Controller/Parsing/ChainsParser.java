package ru.selezneva.iptables.Controller.Parsing;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.CommandExecutor;
import ru.selezneva.iptables.Controller.LinuxCommandExecutor;
import ru.selezneva.iptables.Controller.Operations.enums.CommandName;
import ru.selezneva.iptables.Controller.Operations.enums.Family;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.iptables.Controller.Operations.enums.TableName;
import ru.selezneva.iptables.Model.Chain;
import ru.selezneva.iptables.Model.IptableNode;
import ru.selezneva.iptables.Model.criteria.RuleCriteriaModel;


/**
 * Парсит существующие цепочки.
 */
public class ChainsParser implements Parser {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final int extraSpacesAfterPolicy = 5;
    private final int extraSpacesToRule = 9;
    private List<IptableNode> chains = new LinkedList<>();
    private List<String> rawChains = new LinkedList<>();
    private CommandExecutor commandExecutor;

    /**
     * @param arg arg[0]- table arg[1]- chain
     * @return list chains and rules
     */
    @Override
    public List<IptableNode> parse(final String... arg) {
        commandExecutor = LinuxCommandExecutor.getInstance();
        try {
            commandExecutor.execute("update-alternatives", "--set", "iptables", "/usr/sbin/iptables-nft");
            if (arg.length != 0) {
                if (arg.length == 2) {
                    commandExecutor.execute(Family.IPTABLES.getName(), "-t", arg[0], "-L", arg[1], "-n", "--line-numbers");
                } else {
                    commandExecutor.execute(Family.IPTABLES.getName(), "-t", arg[0], "--list", "-n", "--line-numbers");
                }
            } else {
                commandExecutor.execute(Family.IPTABLES.getName(), CommandName.LIST.getCommand(), "-n", "--line-numbers");
            }
            rawChains = commandExecutor.getLastInputText().stream().filter(x -> !x.isEmpty()).collect(Collectors.toList());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rawChains.size(); i++) {
                TableName tableName = TableName.CUSTOM;
                if (arg.length != 0) {
                    tableName = TableName.valueOf(arg[0]);
                }
                if (rawChains.get(i).contains("Chain")) {
                    try {
                        sb.append(rawChains.get(i + 1)).append("\n");
                        Chain c = new Chain(rawChains.get(i + 1),
                                ParametersVerdict.valueOf(rawChains.get(i + 3).substring(0, rawChains.get(i + 3).length() - extraSpacesAfterPolicy)),
                                tableName);
                        if (arg.length != 0) {
                            parseRules(rawChains.subList(i + extraSpacesToRule, rawChains.size() - 1), c);
                        }
                        chains.add(c);
                    } catch (IllegalArgumentException e) {
                       logger.error(e.getMessage());
                        Chain c = new Chain(rawChains.get(i + 1), ParametersVerdict.NO, tableName);
                        if (arg.length != 0) {
                            parseRules(rawChains.subList(i + extraSpacesToRule, rawChains.size() - 1), c);
                        }
                        chains.add(c);
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return chains;
    }

    private void parseRules(final List<String> subList, final Chain c) {
        int curNum = 1;

        for (int i = 0; i < subList.size(); i++) {
            String str = subList.get(i);
            if (str.contains("Chain")) {
                return;
            }
            if (str.equals("\n" + curNum)) {
                RuleCriteriaModel rule = RuleCriteriaModel.builder()
                        .number(String.valueOf(str))
                        .target(getFromSubList(subList, i + 1))
                        .prot(getFromSubList(subList, i + 2))
                        .opt(getFromSubList(subList, i + 3))
                        .source(getFromSubList(subList, i + 4))
                        .destination(getFromSubList(subList, i + 5))
                        .chain(c.getChainName())
                        .table(c.getTableName())
                        .build();
                c.addSimpleRule(rule);
                curNum++;
            }
        }
    }

    private String getFromSubList(final List<String> subList, final int index) {
        try {
            String s = subList.get(index);
            return s;
        } catch (Exception e) {
            logger.error("getFromSubLis ERROR");
            return "";
        }
    }

}
