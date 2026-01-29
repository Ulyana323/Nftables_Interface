package ru.selezneva.nftables.Model;

import java.util.EnumMap;

public abstract class Criteria<T extends Enum<T>> {
    final Rule owner;
    EnumMap<T, String> paramerers;

    protected Criteria(Rule owner) {
        this.owner = owner;
    }

    abstract void addParameter(Enum<T> criteria, String value);
    abstract void printParams();
}
