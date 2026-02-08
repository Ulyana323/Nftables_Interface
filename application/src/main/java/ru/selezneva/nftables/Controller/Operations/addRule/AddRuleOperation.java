package ru.selezneva.nftables.Controller.Operations.addRule;

import ru.selezneva.nftables.Controller.DoOperation;
import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Controller.Operations.CommandBuilder;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.ModelString;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.CommonCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.SpecialCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.TransportCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.VerdictCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Dialog.ConfirmNewRuleDialog;

import javax.swing.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class AddRuleOperation implements DoOperation {
    private List<UserChoiceDataConsumer> consumers = new LinkedList<>();
    private final List<UserChoiceDataSupplier> suppliers = new LinkedList<>();
    private List<Criteria> criterias = new LinkedList<>();

    private String commandResult;

    public AddRuleOperation(UserChoiceDataSupplier... newRuleDataSuppliers) {
        this.suppliers.addAll(Arrays.asList(newRuleDataSuppliers));
    }

    @Override
    public void doOperation(OperationType operationType) {
        analyzeDataAndMakeConfirm();
        CommonCriteriaParameter common = (CommonCriteriaParameter) criterias.stream().filter(x -> x.toString().equals((ModelString.COMMON.toString()))).collect(Collectors.toList()).get(0);
        TransportCriteriaParameter transport = (TransportCriteriaParameter) criterias.stream().filter(x -> x.toString().equals(ModelString.TRANSPORT.toString())).collect(Collectors.toList()).get(0);
        SpecialCriteriaParameter special = (SpecialCriteriaParameter) criterias.stream().filter(x -> x.toString().equals(ModelString.SPECIAL.toString())).collect(Collectors.toList()).get(0);
        VerdictCriteriaParameter verdict = (VerdictCriteriaParameter) criterias.stream().filter(x -> x.toString().equals(ModelString.VERDICT.toString())).collect(Collectors.toList()).get(0);
        ConfirmNewRuleDialog confirmNewRuleDialog = new ConfirmNewRuleDialog(null, common, transport, special, verdict);
        if (confirmNewRuleDialog.next) {
            commandResult = CommandBuilder.buildNewRule(common, transport, special, verdict);
            int result = inputCommand();
            if (result == 0) {
                JOptionPane.showMessageDialog(confirmNewRuleDialog,
                        "<html> <h3>Успешное создание правила!</h3> <br> <h4>Созданная команда:</h4> " + commandResult + " </br> </html>", "Результат создания правила",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                StringBuilder errorMessage = new StringBuilder();
                LinuxCommandExecutor.getInstance().getLastInputText().stream().forEach(x->{
                    errorMessage.append(x).append(" ");
                });
                JOptionPane.showMessageDialog(confirmNewRuleDialog,
                        "<html> <h3>Ошибка при создании правила!</h3> <br> <h4>Созданная команда:</h4> " + commandResult + " </br>" +
                                " <h4> Вывод ошибки: </h4> " + errorMessage, "Результат создания правила",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
            System.out.println("NO");

        }
    }

    private int inputCommand() {
        try {
            LinuxCommandExecutor executor = LinuxCommandExecutor.getInstance();
            return executor.execute(commandResult.split(" "));
        } catch (IOException e) {
            System.out.println("ERROR inputCommand" + e.getMessage());
            return -1;
        }
    }

    private void analyzeDataAndMakeConfirm() {
        for (UserChoiceDataSupplier supplier : suppliers) {
            this.consumers.add(supplier.gatherData());
        }
        for (UserChoiceDataConsumer consumer : consumers) {
            this.criterias.add(consumer.createCriteria());
        }
    }
}
