package ru.selezneva.nftables.Controller;

import java.io.IOException;
import java.util.List;

public abstract class CommandExecutor {
    protected static String sudoPassword = null;
    protected static String sudoUsername = null;

    public abstract int execute(String... command) throws IOException;
    public abstract List<String> getLastInputText();

}
