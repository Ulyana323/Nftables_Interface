package ru.selezneva.nftables.Model.criteria;

import lombok.Getter;
import ru.selezneva.nftables.Controller.Parsing.ChainsParser;
import ru.selezneva.nftables.Controller.Parsing.Parser;
import ru.selezneva.nftables.Model.IptableNode;

import java.io.IOException;
import java.util.List;

@Getter
public class CommonCriteriaModel {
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
    private final String chain;

    public static Builder Builder() {
        return new Builder();
    }

    private CommonCriteriaModel(Builder b) {
        this.sourceIP = b.sourceIP;
        this.destIP = b.destIP;
        this.sourcePort = b.sourcePort;
        this.destPort = b.destPort;
        this.fromInterface = b.fromInterface;
        this.toInterface = b.toInterface;
        this.fragments = b.fragments;
        this.protocol = b.protocol;
        this.table = b.table;
        this.chain=b.chain;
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
        private  String chain;

        public CommonCriteriaModel build() {
            return new CommonCriteriaModel(this);
        }
        public Builder chain(String chain) {
            this.chain = chain;
            return this;
        }

        public Builder sourceIP(String ip) {
            this.sourceIP = ip;
            return this;
        }

        public  Builder destIP(String ip) {
             this.destIP = ip;
            return this;
        }

        public Builder protocol(String protocol) {
            this.protocol = protocol;
            return this;
        }

        public Builder sourcePort(String port) {
            this.sourcePort = port;
            return this;
        }

        public Builder destPort(String port) {
            this.destPort = port;
            return this;
        }

        public Builder fromInterface(String fromInterface) {
            this.fromInterface = fromInterface;
            return this;
        }

        public Builder toInterface(String toInterface) {
            this.toInterface = toInterface;
            return this;
        }

        public  Builder fragments(boolean fragments) {
            this.fragments = fragments;
            return this;
        }

        public Builder table(String table) {
            this.table = table;
            return this;
        }


    }


}
