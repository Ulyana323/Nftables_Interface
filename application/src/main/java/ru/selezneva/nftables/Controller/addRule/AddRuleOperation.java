package ru.selezneva.nftables.Controller.addRule;

import ru.selezneva.nftables.Controller.DoOperation;
import ru.selezneva.nftables.Model.CommonCriteria;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.newRuleDataConsumer;
import ru.selezneva.nftables.Model.criteria.newRuleDataSupplier;

public class AddRuleOperation implements DoOperation {
    private  newRuleDataConsumer consumer;
    private final newRuleDataSupplier supplier;
    private Criteria criteria;

    private String commandResult;

    public AddRuleOperation(newRuleDataSupplier supplier) {
        this.supplier = supplier;
    }

    @Override
    public void doOperation() {
       this.consumer=supplier.gatherDataOfNewRule();
       this.criteria=consumer.createCriteria();
       System.out.println("Aaaaaaaaaaaaaaaaaaaaaa");
    }
}
