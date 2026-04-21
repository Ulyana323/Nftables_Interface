package ru.selezneva.iptables.Controller.Parsing;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.selezneva.iptables.Controller.CommandExecutor;
import ru.selezneva.iptables.Controller.LinuxCommandExecutor;
import ru.selezneva.iptables.Model.Interface;
import ru.selezneva.iptables.Model.IptableNode;

/**
 * Парсит доступные интерфейсы с /sys/class/net/.
 */
public class InterfacesParcer implements Parser {
    private final Logger logger = LoggerFactory.getLogger(this.getClass().getName());
    private CommandExecutor commandExecutor;
    private List<IptableNode> interfaces = new LinkedList<>();
    private List<String> rawInput = new LinkedList<>();

    /**
     * Парсинг интерфейсов.
     *
     * @param arg доп. аргументы
     * @return список интерфейсов
     */
    @Override
    public List<IptableNode> parse(final String... arg) {
        commandExecutor = LinuxCommandExecutor.getInstance();
        try {
            commandExecutor.execute("ls", "/sys/class/net/");
            rawInput = commandExecutor.getLastInputText();
            StringBuilder sb = new StringBuilder();
            String str = rawInput.get(0);
            String[] interfacesInString = str.split("\n");
            Arrays.stream(interfacesInString).forEach(x -> interfaces.add(new Interface(x)));
            rawInput.forEach(System.out::println);
            return interfaces;
        } catch (IOException e) {
            logger.error(e.getMessage());
        }
        return null;
    }
}
