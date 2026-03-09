package ru.selezneva.nftables.Model.criteria.interfaces;

/**
 * Отдающий данные с пользовательского ввода.
 */
public interface UserChoiceDataSupplier {
    /**
     * Собирает у себя данные и наполняет UserChoiceDataConsumer.
     * @return UserChoiceDataConsumer
     */
    UserChoiceDataConsumer gatherData();
}
