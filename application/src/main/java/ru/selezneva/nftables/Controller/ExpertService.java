package ru.selezneva.nftables.Controller;

import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ExpertService {
    public static String enterRawNFTCommand(String... command) throws IOException, ExecutionException, InterruptedException {
        LinuxCommandExecutor linuxCommandExecutor = LinuxCommandExecutor.getInstance();
        linuxCommandExecutor.executeSudoCommand(command);
        return linuxCommandExecutor.getLastInputText();
    }
}
