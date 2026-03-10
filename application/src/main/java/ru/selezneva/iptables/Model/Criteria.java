package ru.selezneva.iptables.Model;

import lombok.Getter;

import java.util.EnumMap;

public abstract class Criteria<T extends Enum<T>> {
    @Getter
    protected EnumMap<T, String> paramerers;

    protected Criteria() {
    }

    protected abstract void addParameter(Enum<T> criteria, String value);

    public void printParams() {
        for (Object key : paramerers.keySet()) {
            System.out.print(key.toString() + ": ");
            System.out.println(paramerers.get(key));
        }
    }

    public String getParameterValue(Object key) {
        return paramerers.get(key);
    }

}
