package ru.selezneva.nftables.Model.criteria.interfaces;

import ru.selezneva.nftables.Model.Criteria;

/**
 * Создающий критерии из собранных данных с пользовательского ввода.
 */
public interface UserChoiceDataConsumer {
    /**
     * Создать критерии.
     * @return Criteria
     */
    Criteria createCriteria();
}
