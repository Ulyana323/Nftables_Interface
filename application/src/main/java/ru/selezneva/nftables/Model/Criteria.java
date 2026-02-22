package ru.selezneva.nftables.Model;

import lombok.Getter;
import ru.selezneva.nftables.Model.criteria.RuleCriteriaModel;

import java.util.EnumMap;

public abstract class Criteria<T extends Enum<T>> {
    final RuleCriteriaModel owner;
    @Getter
    protected EnumMap<T, String> paramerers;

    protected Criteria(RuleCriteriaModel owner) {
        this.owner = owner;
    }

    protected abstract void addParameter(Enum<T> criteria, String value);
     public void printParams()
    {
        for (Object key : paramerers.keySet()) {
            System.out.print(key.toString()+ ": ");
            System.out.println(paramerers.get(key));
        }
    }
    public String getParameterValue(Object key){
         return paramerers.get(key);
    }

}
