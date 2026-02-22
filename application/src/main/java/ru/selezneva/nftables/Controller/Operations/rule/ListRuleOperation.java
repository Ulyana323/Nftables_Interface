package ru.selezneva.nftables.Controller.Operations.rule;

import lombok.Setter;
import ru.selezneva.nftables.Controller.DoOperation;
import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Controller.Operations.CommandBuilder;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;
import ru.selezneva.nftables.View.Panel.ShowPanel.RulesShowPanel;

import javax.swing.*;

public class ListRuleOperation extends DoOperation {

    @Setter
    private RulesShowPanel rulesShowPanel;

    public ListRuleOperation() {
    }

    @Override
    public void doOperation(OperationType operationType) {

        switch (operationType) {
            case DELETE_RULE: {
                String ruleNum = rulesShowPanel.getSelectedRuleNum();
                String ruleChain = rulesShowPanel.getSelectedRuleChain();
                if (ruleNum == null || ruleChain == null) {
                    JOptionPane.showMessageDialog(rulesShowPanel,
                            "<html> <h3>Ошибка при удалении правила!</h3>"
                            ,"Правило для удаления не выбрано",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(
                        rulesShowPanel,
                        "Вы уверены, что хотите удалить правило под номером " + rulesShowPanel.getSelectedRuleNum() + "?",
                        "Подтверждение удаления",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

                if (confirm == JOptionPane.YES_OPTION) {
                   commandResult = CommandBuilder.buildDeleteRule(ruleNum, ruleChain);
                    int result = inputCommand();
                    if (result == 0) {
                        JOptionPane.showMessageDialog(rulesShowPanel,
                                "<html> <h3>Успешное удаление правила!</h3> <br> <h4>Созданная команда:</h4> " + commandResult , "Результат удаления правила",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        StringBuilder errorMessage = new StringBuilder();
                        LinuxCommandExecutor.getInstance().getLastInputText().stream().forEach(x -> {
                            errorMessage.append(x).append(" ");
                        });
                        JOptionPane.showMessageDialog(rulesShowPanel,
                                "<html> <h3>Ошибка при удалении правила!</h3> <br> <h4>Созданная команда:</h4> " + commandResult + " </br>" +
                                        " <h4> Вывод ошибки: </h4> " + errorMessage, "Результат создания правила",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    System.out.println("NO");

                }
            }
            default:
                return;
        }
    }
}
