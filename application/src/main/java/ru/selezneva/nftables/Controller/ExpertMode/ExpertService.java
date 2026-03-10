package ru.selezneva.nftables.Controller.ExpertMode;

import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.View.utill.StringUtill;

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
     * @param command
     * @return вывод введенной команды
     */
    public static String enterRawNFTCommand(final String... command) throws IOException, ExecutionException, InterruptedException {
        LinuxCommandExecutor linuxCommandExecutor = LinuxCommandExecutor.getInstance();
        linuxCommandExecutor.execute(command);
        System.out.println("1 " + linuxCommandExecutor.getLastInputText().toString());
        System.out.println("2 " + StringUtill.fromListToStr(linuxCommandExecutor.getLastInputText()));
        return StringUtill.fromListToStr(linuxCommandExecutor.getLastInputText());
    }
}
