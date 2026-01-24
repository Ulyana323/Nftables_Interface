package ru.selezneva.nftables.Model;

import ru.selezneva.nftables.Controller.Parsing.enums.ParametersCommon;

public class CommonCriteria extends Criteria implements IptableNode{
    protected CommonCriteria(Rule owner) {
        super(owner);

    }
    @Override
    void addParameter(Enum criteria, String value) {
        this.paramerers.put(criteria,value);
    }

    @Override
    public String render() {
        return null;
    }

    @Override
    public int countNodes() {
        return 0;
    }

    @Override
    public void addChild() {

    }
}
