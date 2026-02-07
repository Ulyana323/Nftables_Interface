package ru.selezneva.nftables.Controller.Parsing;

import ru.selezneva.nftables.Model.IptableNode;

import java.io.IOException;
import java.util.List;

public interface Parser {

    List<IptableNode> parse(String ...arg) throws IOException;
}
