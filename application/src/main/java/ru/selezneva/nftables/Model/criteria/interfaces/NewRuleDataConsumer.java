package ru.selezneva.nftables.Model.criteria.interfaces;

import ru.selezneva.nftables.Model.criteriaWithParameter.Criteria;

public interface NewRuleDataConsumer {
    Criteria createCriteria();
}
