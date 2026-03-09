package ru.selezneva.nftables.Model.criteria.criteriaWithParameter;

import java.util.EnumMap;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.ModelString;

/**
 * Класс, хранящий параметры действия для нового правила со значениями.
 */
public class VerdictCriteriaParameter extends Criteria {
    /**
     * .
     */
    public VerdictCriteriaParameter() {
        super();
        this.paramerers = new EnumMap(ParametersVerdict.class);
    }

    @Override
    public String toString() {
        return ModelString.VERDICT.toString();
    }

    @Override
    public void addParameter(final Enum criteria, final String value) {
        try {
            this.paramerers.put(criteria, value);
        } catch (NullPointerException e) {
            System.out.println("VerdictCriteriaParameFail");
        }
    }
}
