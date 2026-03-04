package ru.selezneva.nftables.Controller.Parsing;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import ru.selezneva.nftables.Controller.CommandExecutor;
import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Model.Interface;
import ru.selezneva.nftables.Model.IptableNode;

/**
 * Парсит доступные интерфейсы с /sys/class/net/.
 */
public class InterfacesParcer implements Parser {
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

            System.out.println("START");
            rawInput.forEach(System.out::println);
            System.out.println("START");
            return interfaces;
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
