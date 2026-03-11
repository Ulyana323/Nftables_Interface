package ru.selezneva.iptables.Model.criteria;

import lombok.Getter;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersSpecial;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.SpecialCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;

/**
 * Модель специальных параметров правила.
 */
@Getter
public final class SpecialCriteriaModel implements UserChoiceDataConsumer {
    private final String sMAc;
    private final String state;
    private final String ttl;
    private final Criteria criteria;

    private SpecialCriteriaModel(final Builder b) {
        this.sMAc = b.sMAc;
        this.state = b.state;
        this.ttl = b.ttl;
        this.criteria = b.criteria;
    }

    /**
     * Билдер.
     * @return Builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Создать критерий.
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
        private String sMAc = "не установлен";
        private String state = "не установлен";
        private String ttl = "не установлен";
        private final SpecialCriteriaParameter criteria = new SpecialCriteriaParameter();

        /**
         * build.
         * @return SpecialCriteriaModel
         */
        public SpecialCriteriaModel build() {
            return new SpecialCriteriaModel(this);
        }

        /**
         * Установить целевой MAC.
         * @param mac MAC
         * @return Builder
         */
        public Builder sMac(final String mac) {
            this.sMAc = mac;
            criteria.addParameter(ParametersSpecial.MAC_SOURCE, sMAc);
            return this;
        }

        /**
         * Установить состояние пакета.
         * @param state  состояние пакета
         * @return Builder
         */
        public Builder state(final String state) {
            this.state = state;
            criteria.addParameter(ParametersSpecial.STATE, state);
            return this;
        }

        /**
         * Установить время жизни.
         * @param ttl ttl
         * @return Builder
         */
        public Builder ttl(final String ttl) {
            this.ttl = ttl;
            criteria.addParameter(ParametersSpecial.TTL, this.ttl);
            return this;
        }


    }


}
