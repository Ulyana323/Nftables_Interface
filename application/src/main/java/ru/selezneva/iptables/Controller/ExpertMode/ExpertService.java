package ru.selezneva.iptables.Controller.ExpertMode;

import ru.selezneva.iptables.Controller.CommandExecutor;
import ru.selezneva.iptables.View.utill.StringUtill;

import java.io.IOException;
import java.util.concurrent.ExecutionException;


/**
 * Класс для ввода сырых iptables команд.
 *
 */
public final class ExpertService {
    private ExpertService() {
    }

    /**
     * Ввод  iptables команды.
     *
     * @param commandExecutor кто введет команду
     * @param command команда в виде массива строк
     * @return вывод введенной команды
     */
    public static String enterRawNFTCommand(final CommandExecutor commandExecutor, final String... command) throws IOException, ExecutionException, InterruptedException {
        commandExecutor.execute(command);
        System.out.println(StringUtill.fromListToStr(commandExecutor.getLastInputText()));
        return StringUtill.fromListToStr(commandExecutor.getLastInputText());
    }
}
