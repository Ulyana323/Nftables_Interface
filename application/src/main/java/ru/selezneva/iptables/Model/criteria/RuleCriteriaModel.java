package ru.selezneva.iptables.Model.criteria;

import java.util.List;

import lombok.Data;
import lombok.Setter;

import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersRule;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.iptables.Controller.Operations.enums.TableName;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.IptableNode;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.RuleCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;

/**
 * Модель параметров правила.
 */
@Data
@Setter
public final class RuleCriteriaModel implements UserChoiceDataConsumer {
    private final String num;
    private final ParametersVerdict target;
    private final String prot;
    private final String opt;
    private final String source;
    private final String destination;
    private final String chain;
    private final TableName table;
    private final Criteria criteria;

    private RuleCriteriaModel(final Builder b) {
        this.num = b.num;
        this.target = b.target;
        this.prot = b.prot;
        this.opt = b.opt;
        this.source = b.source;
        this.destination = b.destination;
        this.chain = b.chain;
        this.table = b.table;
        this.criteria = b.criteria;
    }

    /**
     * @return Builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Получить все параметры в строку.
     * @return строка параметров через пробел
     */
    public String getCriteriaInString() {
        return ((RuleCriteriaParameter) criteria).getParamString();
    }

    /**
     * Получить цепочки.
     * @return список цепочек
     */
    public List<IptableNode> getChains() {
        return MainController.get().getChains();
    }

    /**
     * Создать критерию.
     * @return Criteria
     */
    @Override
    public Criteria createCriteria() {
        return criteria;
    }

    /**
     * Билдер.
     */
    public static class Builder {
        private final RuleCriteriaParameter criteria = new RuleCriteriaParameter();
        private String num;
        private ParametersVerdict target;
        private String prot;
        private String opt;
        private String source;
        private String destination;
        private String chain;
        private TableName table;

        /**
         * Установить номер правила.
         * @param num номер
         * @return Builder
         */
        public Builder number(final String num) {
            this.num = num;
            criteria.addParameter(ParametersRule.NUM, num);
            return this;
        }

        /**
         * Установить цепочку.
         * @param chainName имя цепочки
         * @return Builder
         */
        public Builder chain(final String chainName) {
            this.chain = chainName;
            criteria.addParameter(ParametersRule.CHAIN, chainName);
            return this;
        }

        /**
         * Установить протокол.
         * @param prot протокол
         * @return Builder
         */
        public Builder prot(final String prot) {
            this.prot = prot;
            criteria.addParameter(ParametersRule.PROT, prot);
            return this;
        }

        /**
         * Установить доп параметры.
         * @param opt доп параметры
         * @return Builder
         */
        public Builder opt(final String opt) {
            this.opt = opt;
            criteria.addParameter(ParametersRule.OPT, opt);
            return this;
        }

        /**
         * Установить исходный ip.
         * @param source ip
         * @return Builder
         */
        public Builder source(final String source) {
            this.source = source;
            criteria.addParameter(ParametersRule.SOURCE, source);
            return this;
        }

        /**
         * Установить целевой ip.
         * @param destination ip
         * @return Builder
         */
        public Builder destination(final String destination) {
            this.destination = destination;
            criteria.addParameter(ParametersRule.DESTINATION, destination);
            return this;
        }

        /**
         * Установить параметр таблицы.
         * @param tablename имя таблицы
         * @return Builder
         */
        public Builder table(final TableName tablename) {
            this.table = tablename;
            criteria.addParameter(ParametersRule.TABLE, tablename.getName());
            return this;
        }

        /**
         * Установить параметр цели.
         * @param target имя цели
         * @return Builder
         */
        public Builder target(final String target) {
            for (ParametersVerdict verdict : ParametersVerdict.values()) {
                if (verdict.name().equals(target)) {
                    this.target = verdict;
                    criteria.addParameter(ParametersRule.TARGET, target);
                }
            }
            if (this.target == null) {
                this.target = ParametersVerdict.NO;
                criteria.addParameter(ParametersRule.TARGET, target);
            }
            return this;
        }

        /**
         * build.
         * @return RuleCriteriaModel
         */
        public RuleCriteriaModel build() {
            return new RuleCriteriaModel(this);
        }

    }
}

