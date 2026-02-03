package ru.selezneva.nftables.Controller.Parsing;

import ru.selezneva.nftables.Model.IptableNode;

import java.io.IOException;
import java.util.List;

public class InterfacesParcer implements Parser{

    //todo  ls /sys/class/net/
    @Override
    public List<IptableNode> parse(String... arg) throws IOException {
        return null;
    }
}
