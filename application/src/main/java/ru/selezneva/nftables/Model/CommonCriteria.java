package ru.selezneva.nftables.Model;


import ru.selezneva.nftables.Controller.Parsing.enums.ParametersCommon;

import java.util.EnumMap;

public class CommonCriteria extends Criteria implements IptableNode{
    public CommonCriteria() {
        super(null);
        this.paramerers= new EnumMap<>(ParametersCommon.class);

    }
    @Override
   public void addParameter(Enum criteria, String value) {
        try {
            this.paramerers.put(criteria, value);
        }catch (NullPointerException e){
            System.out.println("CommonCriteriAddParam");
        }
    }

    public void printParams()
    {
        for (Object key : paramerers.keySet()) {
            System.out.println(key.toString());
            System.out.println(paramerers.get(key));
        }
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
