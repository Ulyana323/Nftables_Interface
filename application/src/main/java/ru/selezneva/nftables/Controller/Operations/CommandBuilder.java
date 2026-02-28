package ru.selezneva.nftables.Controller.Operations;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersSpecial;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersTransportProtocol;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.*;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

public class CommandBuilder {

    private static String[] emptyParameterSign = {"не установлен", "не установлено", "не учитывать", "не установлены"};

    public static String buildNewRule(CommonCriteriaParameter commonCriteriaParameter, TransportCriteriaParameter transportCriteriaParameter, SpecialCriteriaParameter specialCriteriaParameter,
                                      VerdictCriteriaParameter verdictCriteriaParameter) {

        EnumMap<ParametersCommon, String> commonParameters = commonCriteriaParameter.getParamerers();
        EnumMap<ParametersTransportProtocol, String> transportParameters = transportCriteriaParameter.getParamerers();
        EnumMap<ParametersSpecial, String> specialParameters = specialCriteriaParameter.getParamerers();
        EnumMap<ParametersVerdict, String> verdictParameters = verdictCriteriaParameter.getParamerers();

        StringBuilder endRuleDefinition = new StringBuilder();
        endRuleDefinition.append("iptables -t ");
        endRuleDefinition.append(commonParameters.get(ParametersCommon.TABLE));
        endRuleDefinition.append(" -A ");
        endRuleDefinition.append(commonParameters.get(ParametersCommon.CHAIN));

        for (Map.Entry<ParametersCommon, String> p : commonParameters.entrySet()) {
            if (!Arrays.stream(emptyParameterSign).anyMatch(x -> x.equals(p.getValue())) && !p.getKey().equals(ParametersCommon.CHAIN)
                    && !p.getKey().equals(ParametersCommon.TABLE)) {
                endRuleDefinition.append(p.getKey().getCriterion() + p.getValue());
            }
        }
        for (Map.Entry<ParametersTransportProtocol, String> p : transportParameters.entrySet()) {
            if (!Arrays.stream(emptyParameterSign).anyMatch(x -> x.equals(p.getValue()))) {
                endRuleDefinition.append(p.getKey().getCriterion() + p.getValue());
            }
        }
        for (Map.Entry<ParametersSpecial, String> p : specialParameters.entrySet()) {
            if (!Arrays.stream(emptyParameterSign).anyMatch(x -> x.equals(p.getValue()))) {
                endRuleDefinition.append(p.getKey().getCriterion() + p.getValue());
            }
        }
        for (Map.Entry<ParametersVerdict, String> p : verdictParameters.entrySet()) {
            if (!Arrays.stream(emptyParameterSign).anyMatch(x -> x.equals(p.getValue())) && !p.getKey().equals(ParametersVerdict.TARGET)) {
                endRuleDefinition.append(p.getKey().getCriterion() + p.getValue());
            }
        }
        System.out.println(String.valueOf(endRuleDefinition));
        return String.valueOf(endRuleDefinition);
    }

    public static String buildNewChain(ChainCriteriaParameter criteria) {
        EnumMap<ParametersCommon, String> parameters = criteria.getParamerers();

        StringBuilder endRuleDefinition = new StringBuilder();
        endRuleDefinition.append("iptables -t ");
        endRuleDefinition.append(parameters.get(ParametersCommon.TABLE));
        endRuleDefinition.append(" -N ");
        endRuleDefinition.append(parameters.get(ParametersCommon.CHAIN));

        return String.valueOf(endRuleDefinition);

    }

    public static String buildDeleteChain(ChainCriteriaParameter criteria) {
        EnumMap<ParametersCommon, String> parameters = criteria.getParamerers();

        StringBuilder endRuleDefinition = new StringBuilder();
        endRuleDefinition.append("iptables -X ");
        endRuleDefinition.append(parameters.get(ParametersCommon.CHAIN));

        return String.valueOf(endRuleDefinition);

    }

    public static String buildDeleteRule(String num, String chain) {

        StringBuilder endRuleDefinition = new StringBuilder();
        endRuleDefinition.append("iptables -D ").append(chain).append(" ").append(num);

        return String.valueOf(endRuleDefinition);

    }

}

