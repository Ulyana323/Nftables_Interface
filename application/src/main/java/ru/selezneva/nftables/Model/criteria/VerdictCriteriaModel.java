package ru.selezneva.nftables.Model.criteria;

import lombok.Builder;
import ru.selezneva.nftables.Controller.Parsing.enums.Target;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataConsumer;
import ru.selezneva.nftables.Model.criteriaWithParameter.Criteria;

import javax.swing.*;
import java.util.List;

@Builder
public class VerdictCriteriaModel implements NewRuleDataConsumer {

    private Target target;
    private String toChain;
    private String log_prefix;
    private String log_level;

    public Target parseTarget(List<JRadioButton> targets)
    {
        for (JRadioButton button : targets) {
            if(button.isSelected())
            {
                target=Target.valueOf(button.getText());
            }
        }
        return target;
    }


    @Override
    public Criteria createCriteria() {
        return null;
    }
}
