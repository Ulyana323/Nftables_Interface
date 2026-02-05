package ru.selezneva.nftables.Controller.Parsing;

import ru.selezneva.nftables.Controller.CommandExecutor;
import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Model.Interface;
import ru.selezneva.nftables.Model.IptableNode;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class InterfacesParcer implements Parser {

    //todo  ls /sys/class/net/
    private CommandExecutor commandExecutor;
    private List<IptableNode> interfaces = new LinkedList<>();
    private List<String> rawInput = new LinkedList<>();

    @Override
    public List<IptableNode> parse(String... arg) throws IOException {
        commandExecutor = LinuxCommandExecutor.getInstance();
        try {
            commandExecutor.execute("ls", "/sys/class/net/");
            rawInput = commandExecutor.getLastInputText();
            StringBuilder sb = new StringBuilder();
            String str = rawInput.get(0);
            String[] interfacesInString = str.split("\n");
            Arrays.stream(interfacesInString).forEach(x->interfaces.add(new Interface(x)));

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
