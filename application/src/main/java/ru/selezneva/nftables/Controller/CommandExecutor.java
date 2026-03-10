package ru.selezneva.nftables.Controller;

import java.io.IOException;
import java.util.List;

/**
 * Выполняющий введенную команду.
 */
public abstract class CommandExecutor {

    /**
     * Выполнить команду.
     * @param command список слов команды
     * @return код выполнения команды
     * @throws IOException ошибка ввода-вывода
     */
    public abstract int execute(String... command) throws IOException;

    /**
     * Получить вывод последней команды.
     * @return Список разделенных слов из вывода
     */
    public abstract List<String> getLastInputText();

}
