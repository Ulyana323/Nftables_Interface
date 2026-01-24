package ru.selezneva.nftables.Controller;

import java.io.IOException;
import java.util.List;

public interface CommandExecutor {
     int  execute(String... command) throws IOException;
      List<String> getLastInputText();

}
