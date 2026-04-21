package ru.selezneva.iptables.Controller.Operations;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersSpecial;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersTransportProtocol;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersVerdict;

import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.ChainCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.CommonCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.SpecialCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.TransportCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.VerdictCriteriaParameter;


/**
 * Билдер команд.
 */
public final class CommandBuilder {
    private static String[] emptyParameterSign = {"не установлен", "не установлено", "не учитывать", "не установлены"};

    private CommandBuilder() {

    }

    /**
     * Создает команду для создания нового правила, основываясь на полученных критериях.
     * @param commonCriteriaParameter общие критерии
     * @param transportCriteriaParameter критерии транспортного протокола
     * @param specialCriteriaParameter специальные критерии
     * @param verdictCriteriaParameter критерии действия
     * @return команду для Linux консоли
     */
    public static String buildNewRule(final CommonCriteriaParameter commonCriteriaParameter,
                                      final TransportCriteriaParameter transportCriteriaParameter,
                                      final SpecialCriteriaParameter specialCriteriaParameter,
                                      final VerdictCriteriaParameter verdictCriteriaParameter) {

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
        //System.out.println(String.valueOf(endRuleDefinition));
        return String.valueOf(endRuleDefinition);
    }

    /**
     * Создает команду для создания новой цепочки.
     * @param criteria параметры для команды
     * @return команду для Linux консоли
     */
    public static String buildNewChain(final ChainCriteriaParameter criteria) {
        EnumMap<ParametersCommon, String> parameters = criteria.getParamerers();

        StringBuilder endRuleDefinition = new StringBuilder();
        endRuleDefinition.append("iptables -t ");
        endRuleDefinition.append(parameters.get(ParametersCommon.TABLE));
        endRuleDefinition.append(" -N ");
        endRuleDefinition.append(parameters.get(ParametersCommon.CHAIN));

        return String.valueOf(endRuleDefinition);

    }

    /**
     * Создает команду для удаления цепочки.
     * @param criteria данные цепочки
     * @return команду для Linux консоли
     */
    public static String buildDeleteChain(final ChainCriteriaParameter criteria) {
        EnumMap<ParametersCommon, String> parameters = criteria.getParamerers();

        StringBuilder endRuleDefinition = new StringBuilder();
        endRuleDefinition.append("iptables -X ");
        endRuleDefinition.append(parameters.get(ParametersCommon.CHAIN));

        return String.valueOf(endRuleDefinition);

    }

    /**
     * Создает команду для удаления цепочки.
     * @param num номер правила
     * @param chain имя цепочки
     * @return команду для Linux консоли
     */
    public static String buildDeleteRule(final String num, final String chain) {

        StringBuilder endRuleDefinition = new StringBuilder();
        endRuleDefinition.append("iptables -D ").append(chain).append(" ").append(num);

        return String.valueOf(endRuleDefinition);

    }

}

