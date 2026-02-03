package ru.selezneva.nftables.Controller.Operations.addRule;

import ru.selezneva.nftables.Controller.DoOperation;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.ModelString;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.NewRuleDataSupplier;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.CommonCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.SpecialCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.TransportCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.VerdictCriteriaParameter;
import ru.selezneva.nftables.View.Dialog.ConfirmNewRuleDialog;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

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
       analyzeDataAndMakeConfirm();
       CommonCriteriaParameter common = (CommonCriteriaParameter) criterias.stream().filter(x-> x.toString().equals((ModelString.COMMON.toString()))).collect(Collectors.toList()).get(0);
        TransportCriteriaParameter transport = (TransportCriteriaParameter) criterias.stream().filter(x-> x.toString().equals(ModelString.TRANSPORT.toString())).collect(Collectors.toList()).get(0);
        SpecialCriteriaParameter special = (SpecialCriteriaParameter) criterias.stream().filter(x-> x.toString().equals(ModelString.SPECIAL.toString())).collect(Collectors.toList()).get(0);
        VerdictCriteriaParameter verdict = (VerdictCriteriaParameter) criterias.stream().filter(x-> x.toString().equals(ModelString.VERDICT.toString())).collect(Collectors.toList()).get(0);
        ConfirmNewRuleDialog confirmNewRuleDialog= new ConfirmNewRuleDialog(null,common,transport,special,verdict);
        if(confirmNewRuleDialog.next){
           CommandBuilder.buildNewRule(common,transport,special,verdict);
        }else{
            System.out.println("NO");
        }


    }

    private void analyzeDataAndMakeConfirm(){
        for (NewRuleDataSupplier supplier : suppliers) {
            this.consumers.add(supplier.gatherDataOfNewRule());
        }
        for (NewRuleDataConsumer consumer : consumers) {
            this.criterias.add(consumer.createCriteria());
        }
    }
}
