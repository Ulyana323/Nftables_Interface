package ru.selezneva.iptables.Controller.Operations.rule;

import javax.swing.JOptionPane;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import ru.selezneva.iptables.Controller.Operation;
import ru.selezneva.iptables.Controller.LinuxCommandExecutor;
import ru.selezneva.iptables.Controller.Operations.CommandBuilder;
import ru.selezneva.iptables.Controller.Operations.enums.OperationType;
import ru.selezneva.iptables.Model.Criteria;
import ru.selezneva.iptables.Model.ModelString;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.CommonCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.SpecialCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.TransportCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.VerdictCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.iptables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.iptables.View.Dialog.ConfirmNewRuleDialog;

/**
 * Операция создания правила.
 */
public class AddRuleOperation extends Operation {
    private List<UserChoiceDataConsumer> consumers = new LinkedList<>();
    private final List<UserChoiceDataSupplier> suppliers = new LinkedList<>();
    private List<Criteria> criterias = new LinkedList<>();

    /**
     * Конструктор.
     * @param newRuleDataSuppliers источники критериев для нового правила.
     */
    public AddRuleOperation(final UserChoiceDataSupplier... newRuleDataSuppliers) {
        this.suppliers.addAll(Arrays.asList(newRuleDataSuppliers));
    }

    /**
     * Создать правило.
     * @param operationType Тип операции
     */
    @Override
    public void doOperation(final OperationType operationType) {
        analyzeDataAndMakeConfirm();
        CommonCriteriaParameter common = (CommonCriteriaParameter) criterias.stream()
                .filter(x -> x.toString().equals((ModelString.COMMON.toString()))).collect(Collectors.toList()).get(0);
        TransportCriteriaParameter transport = (TransportCriteriaParameter) criterias.stream()
                .filter(x -> x.toString().equals(ModelString.TRANSPORT.toString())).collect(Collectors.toList()).get(0);
        SpecialCriteriaParameter special = (SpecialCriteriaParameter) criterias.stream()
                .filter(x -> x.toString().equals(ModelString.SPECIAL.toString())).collect(Collectors.toList()).get(0);
        VerdictCriteriaParameter verdict = (VerdictCriteriaParameter) criterias.stream()
                .filter(x -> x.toString().equals(ModelString.VERDICT.toString())).collect(Collectors.toList()).get(0);
        ConfirmNewRuleDialog confirmNewRuleDialog = new ConfirmNewRuleDialog(null, common, transport, special, verdict);
        if (confirmNewRuleDialog.isNext()) {
           super.setCommandResult(CommandBuilder.buildNewRule(common, transport, special, verdict));
            int result = inputCommand();
            if (result == 0) {
                JOptionPane.showMessageDialog(confirmNewRuleDialog,
                        "<html> <h3>Успешное создание правила!</h3> <br> <h4>Созданная команда:</h4> "
                                + super.getCommandResult() + " </br> </html>", "Результат создания правила",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                StringBuilder errorMessage = new StringBuilder();
                LinuxCommandExecutor.getInstance().getLastInputText().stream().forEach(x -> {
                    errorMessage.append(x).append(" ");
                });
                JOptionPane.showMessageDialog(confirmNewRuleDialog,
                        "<html> <h3>Ошибка при создании правила!</h3> <br> <h4>Созданная команда:</h4> "
                                + super.getCommandResult() + " </br>"
                                + " <h4> Вывод ошибки: </h4> " + errorMessage, "Результат создания правила",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
            System.out.println("NO");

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
