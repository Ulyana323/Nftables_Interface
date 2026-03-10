package ru.selezneva.iptables.Model.criteria;

import java.util.List;

import lombok.Getter;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.CommonCriteriaParameter;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.IptableNode;
import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;


/**
 * Модель критериев для правила.
 */
@Getter
public final class CommonCriteriaModel implements UserChoiceDataConsumer {
    private final String table;
    private final String sourceIP;
    private final String destIP;
    private final String fromInterface;
    private final String toInterface;
    private final boolean fragments;
    private final String chain;
    private final Criteria criteria;

    private CommonCriteriaModel(final Builder b) {
        this.sourceIP = b.sourceIP;
        this.destIP = b.destIP;
        this.fromInterface = b.fromInterface;
        this.toInterface = b.toInterface;
        this.fragments = b.fragments;
        this.table = b.table;
        this.chain = b.chain;
        this.criteria = b.criteria;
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
     * Получить текущие цепочки.
     *
     * @return список цепочек
     */
    public List<IptableNode> getChains() {
        return MainController.get().getChains();
    }

    /**
     * Получить список интерфейсов.
     *
     * @return список интерфейсов
     */
    public List<IptableNode> getInterfaces() {
        return MainController.get().getInterfaces();
    }

    /**
     * Создать заполненные критерии флаг-параметр.
     *
     * @return Criteria
     */
    @Override
    public Criteria createCriteria() {
        criteria.printParams();
        return criteria;
    }

    /**
     * Билдер.
     */
    public static class Builder {
        private String sourceIP = "не установлен";
        private String destIP = "не установлен";
        private String fromInterface = "не установлен";
        private String toInterface = "не установлен";
        private String table;
        private boolean fragments;
        private String chain;
        private final CommonCriteriaParameter criteria = new CommonCriteriaParameter();

        /**
         * Создать экземпляр модели.
         *
         * @return CommonCriteriaModel
         */
        public CommonCriteriaModel build() {
            return new CommonCriteriaModel(this);
        }

        /**
         * Установить параметр ip источника.
         *
         * @param ip ip источника
         * @return Builder
         */
        public Builder sourceIP(final String ip) {
            this.sourceIP = ip;
            criteria.addParameter(ParametersCommon.SOURCE_IP, sourceIP);
            return this;
        }

        /**
         * Установить параметр ip получателя.
         *
         * @param ip ip
         * @return Builder
         */
        public Builder destIP(final String ip) {
            this.destIP = ip;
            criteria.addParameter(ParametersCommon.DEST_IP, destIP);
            return this;
        }

        /**
         * Установить параметр исходящий интерфейс.
         *
         * @param fromInterface имя интерфейса
         * @return Builder
         */
        public Builder fromInterface(final String fromInterface) {
            this.fromInterface = fromInterface;
            criteria.addParameter(ParametersCommon.IN_INTERFACE, fromInterface);
            return this;
        }

        /**
         * Установить параметр принимающего интерфейса.
         * @param toInterface принимающий интерфейс
         * @return Builder
         */
        public Builder toInterface(final String toInterface) {
            this.toInterface = toInterface;
            criteria.addParameter(ParametersCommon.OUT_INTERFACE, toInterface);
            return this;
        }

        /**
         * Установить параметр учитывания фрагментации.
         * @param fragments учитывать/нет
         * @return Builder
         */
        public Builder fragments(final boolean fragments) {
            this.fragments = fragments;
            if (fragments) {
                this.criteria.addParameter(ParametersCommon.FRAGMENT, "");
            } else {
                this.criteria.addParameter(ParametersCommon.FRAGMENT, "не учитывать");
            }
            return this;
        }

        /**
         * Установить параметр таблицы.
         * @param table имя таблицы
         * @return Builder
         */
        public Builder table(final String table) {
            this.table = table;
            this.criteria.addParameter(ParametersCommon.TABLE, table);
            return this;
        }

        /**
         * Установить параметр цепочки.
         * @param chain имя цепочки
         * @return Builder
         */
        public Builder chain(final String chain) {
            this.chain = chain;
            this.criteria.addParameter(ParametersCommon.CHAIN, chain);
            return this;
        }


    }


}
