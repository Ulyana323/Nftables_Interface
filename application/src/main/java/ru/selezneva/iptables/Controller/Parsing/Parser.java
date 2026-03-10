package ru.selezneva.iptables.Controller.Parsing;

import java.io.IOException;
import java.util.List;

import ru.selezneva.iptables.Model.IptableNode;

/**
 * Парсит таблицы/цепочки/правила.
 */
public interface Parser {
    /**
     * Парсит что-то.
     * @param arg доп параметры
     * @return список таблиц/цепочек/правил
     * @throws IOException ошибка ввода-вывода
     */
    List<IptableNode> parse(String... arg) throws IOException;
}
