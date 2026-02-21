package ru.selezneva.nftables.Controller.Operations.rule;

import ru.selezneva.nftables.Controller.DoOperation;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;

import java.util.LinkedList;
import java.util.List;

public class ListRuleOperation implements DoOperation {
    private UserChoiceDataConsumer consumer;
    private UserChoiceDataSupplier left;
    private UserChoiceDataSupplier right;

    public ListRuleOperation(UserChoiceDataSupplier supplier) {
        this.left = supplier;
    }

    @Override
    public void doOperation(OperationType operationType) {

    }
}
