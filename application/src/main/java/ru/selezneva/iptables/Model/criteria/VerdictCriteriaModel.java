package ru.selezneva.iptables.Model.criteria;

import lombok.Getter;

import ru.selezneva.iptables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.VerdictCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;

/**
 * Модель параметров действия.
 */
@Getter
public final class VerdictCriteriaModel implements UserChoiceDataConsumer {
    private final String target;
    private final String toChain;
    private final String logPrefix;
    private final String logLevel;
    private final Criteria criteria;


    private VerdictCriteriaModel(final Builder b) {
        this.target = b.target;
        this.toChain = b.toChain;
        this.logLevel = b.logLevel;
        this.logPrefix = b.logPrefix;
        this.criteria = b.criteria;
    }

    /**
     * builder.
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
        private String target = "не установлена";
        private String toChain = "не установлена";
        private String logPrefix = "не установлен";
        private String logLevel = "не установлен";
        private final VerdictCriteriaParameter criteria = new VerdictCriteriaParameter();

        /**
         * build.
         * @return VerdictCriteriaModel
         */
        public VerdictCriteriaModel build() {
            return new VerdictCriteriaModel(this);
        }

        /**
         * Установить параметр цели.
         * @param target имя цели
         * @return Builder
         */
        public Builder target(final String target) {
            this.target = target;
            switch (target) {
                case "ACCEPT": {
                    criteria.addParameter(ParametersVerdict.ACCEPT, "");
                    criteria.addParameter(ParametersVerdict.TARGET, "принять");
                    break;
                }
                case "DROP": {
                    criteria.addParameter(ParametersVerdict.DROP, "");
                    criteria.addParameter(ParametersVerdict.TARGET, "отбросить");
                    break;
                }
                case "REJECT": {
                    criteria.addParameter(ParametersVerdict.REJECT, "");
                    criteria.addParameter(ParametersVerdict.TARGET, "не принимать");
                    break;
                }
                case "JUMP": {
                    criteria.addParameter(ParametersVerdict.JUMP_TO_CHAIN, toChain);
                    criteria.addParameter(ParametersVerdict.TARGET, "переход к цепочке");
                    break;
                }
                case "LOG": {
                    criteria.addParameter(ParametersVerdict.LOG, "");
                    criteria.addParameter(ParametersVerdict.TARGET, "логировать");
                    break;
                }
                default: {
                    criteria.addParameter(ParametersVerdict.TARGET, "в соответствии с политикой цепочки");
                    break;
                }
            }
            return this;
        }

        /**
         * Установить прыжок на цепочку.
         * @param chain имя цепочки
         * @return Builder
         */
        public Builder toChain(final String chain) {
            this.toChain = chain;
            criteria.addParameter(ParametersVerdict.JUMP_TO_CHAIN, chain);
            return this;
        }

        /**
         * Установить префикс лога.
         * @param logPefix  префикс лога
         * @return Builder
         */
        public Builder logPrefix(final String logPefix) {
            this.logPrefix = logPefix;
            criteria.addParameter(ParametersVerdict.LOG_PREFIX, logPefix);
            return this;
        }

        /**
         * Установить уровень логирования.
         * @param logLevel log_level
         * @return Builder
         */
        public Builder logLevel(final String logLevel) {
            this.logLevel = logLevel;
            criteria.addParameter(ParametersVerdict.LOG_LEVEL, logLevel);
            return this;
        }
    }


}
