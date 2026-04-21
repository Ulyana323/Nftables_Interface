package ru.selezneva.iptables.Controller.ExpertMode;

import java.io.IOException;
import java.util.concurrent.ExecutionException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.CommandExecutor;
import ru.selezneva.iptables.View.utill.StringUtill;

/**
 * Класс для ввода сырых iptables команд.
 *
 */
public final class ExpertService {
    private static final Logger logger = LoggerFactory.getLogger(ExpertService.class);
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
        logger.info(StringUtill.fromListToStr(commandExecutor.getLastInputText()));
        return StringUtill.fromListToStr(commandExecutor.getLastInputText());
    }
}
