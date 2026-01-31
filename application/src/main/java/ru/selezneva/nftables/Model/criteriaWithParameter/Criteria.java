package ru.selezneva.nftables.Model.criteriaWithParameter;

import ru.selezneva.nftables.Model.Rule;

import java.util.EnumMap;

public abstract class Criteria<T extends Enum<T>> {
    final Rule owner;
    EnumMap<T, String> paramerers;

    protected Criteria(Rule owner) {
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
}
