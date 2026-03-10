package ru.selezneva.iptables.Model.criteria.interfaces;

import ru.selezneva.iptables.Model.Criteria;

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
