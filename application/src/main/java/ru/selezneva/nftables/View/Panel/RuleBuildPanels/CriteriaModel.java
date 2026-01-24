package ru.selezneva.nftables.View.Panel.RuleBuildPanels;

import lombok.Getter;
import ru.selezneva.nftables.Controller.Parsing.ChainsParser;
import ru.selezneva.nftables.Controller.Parsing.Parser;
import ru.selezneva.nftables.Model.IptableNode;

import java.io.IOException;
import java.util.List;

@Getter
public class CriteriaModel {
    private final String table;
    private List<IptableNode> chains;
    private final String sourceIP;
    private final String destIP;
    private final String protocol;
    private final String sourcePort;
    private final String destPort;
    private final String fromInterface;
    private final String toInterface;
    private final boolean fragments;

    public static Builder Builder() {
        return new Builder();
    }

    private CriteriaModel(Builder b) {
        this.sourceIP = b.sourceIP;
        this.destIP = b.destIP;
        this.sourcePort = b.sourcePort;
        this.destPort = b.destPort;
        this.fromInterface = b.fromInterface;
        this.toInterface = b.toInterface;
        this.fragments = b.fragments;
        this.protocol = b.protocol;
        this.table = b.table;
        try {
            parseChain();
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private void parseChain() throws IOException {
        Parser parseChains = new ChainsParser();
        this.chains = parseChains.parse();
    }

    public List<IptableNode> getChains() throws IOException {
        Parser parseChains = new ChainsParser();
        this.chains = parseChains.parse();
        return this.chains;
    }


    public static class Builder {
        private String sourceIP = "не установлен";
        private String destIP = "не установлен";
        private String protocol = "не установлен";
        private String sourcePort = "не установлен";
        private String destPort = "не установлен";
        private String fromInterface = "не установлен";
        private String toInterface = "не установлен";
        private String table = "filter";
        private boolean fragments;

        CriteriaModel build() {
            return new CriteriaModel(this);
        }

        Builder sourceIP(String ip) {
            this.sourceIP = ip;
            return this;
        }

        Builder destIP(String ip) {
            this.destIP = ip;
            return this;
        }

        Builder protocol(String protocol) {
            this.protocol = protocol;
            return this;
        }

        Builder sourcePort(String port) {
            this.sourcePort = port;
            return this;
        }

        Builder destPort(String port) {
            this.destPort = port;
            return this;
        }

        Builder fromInterface(String fromInterface) {
            this.fromInterface = fromInterface;
            return this;
        }

        Builder toInterface(String toInterface) {
            this.toInterface = toInterface;
            return this;
        }

        Builder fragments(boolean fragments) {
            this.fragments = fragments;
            return this;
        }

        Builder table(String table) {
            this.table = table;
            return this;
        }


    }


}
