package ru.selezneva.nftables.Controller.Operations.addRule;

import ru.selezneva.nftables.Controller.DoOperation;
import ru.selezneva.nftables.Model.criteriaWithParameter.Criteria;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataSupplier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class AddRuleOperation implements DoOperation {
    private List<NewRuleDataConsumer> consumers=new LinkedList<>();
    private final List<NewRuleDataSupplier> suppliers= new LinkedList<>();
    private List<Criteria> criterias= new LinkedList<>();

    private String commandResult;

    public AddRuleOperation(NewRuleDataSupplier ...newRuleDataSuppliers) {
        this.suppliers.addAll(Arrays.asList(newRuleDataSuppliers));
    }

    @Override
    public void doOperation() {
        for (NewRuleDataSupplier supplier : suppliers) {
            this.consumers.add(supplier.gatherDataOfNewRule());
        }
        for (NewRuleDataConsumer consumer : consumers) {
            this.criterias.add(consumer.createCriteria());
        }
    }
}
