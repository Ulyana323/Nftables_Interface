package ru.selezneva.iptables.Model.criteria;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.ChainCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;

/**
 * Модель данных для цепочки и ее критериев.
 */
public final class ChainCriteriaModel implements UserChoiceDataConsumer {
    private final String table;
    private final String policy;
    private final String chain;
    private final Criteria criteria;

    private ChainCriteriaModel(final Builder b) {
        this.table = b.table;
        this.policy = b.policy;
        this.chain = b.chain;
        this.criteria = b.params;

    }

    /**
     * Получить билдер.
     *
     * @return Builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Создать критерии флаг-параметр.
     *
     * @return критерии
     */
    @Override
    public Criteria createCriteria() {
        return criteria;
    }

    public final static class Builder {
        private final ChainCriteriaParameter params = new ChainCriteriaParameter();
        private String table;
        private String policy;
        private String chain;

        /**
         * Созждать экземпляр модели.
         *
         * @return ChainCriteriaModel
         */
        public ChainCriteriaModel build() {
            return new ChainCriteriaModel(this);
        }

        /**
         * Установить таблицу.
         *
         * @param table таблица
         * @return Builder
         */
        public Builder table(final String table) {
            this.table = table;
            params.addParameter(ParametersCommon.TABLE, table);
            return this;
        }

        /**
         * Установить имя цепочки.
         *
         * @param chain имя цепочки
         * @return Builder
         */
        public Builder chain(final String chain) {
            this.chain = chain;
            params.addParameter(ParametersCommon.CHAIN, chain);
            return this;
        }

        /**
         * Установить политику цепочки по умолчанию.
         *
         * @param policy политика по умолчанию
         * @return Builder
         */
        public Builder policy(final String policy) {
            this.policy = policy;
            params.addParameter(ParametersCommon.POLICY, policy);
            return this;
        }

    }
}
