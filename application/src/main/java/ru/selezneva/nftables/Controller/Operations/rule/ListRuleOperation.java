package ru.selezneva.nftables.Controller.Operations.rule;

import javax.swing.JOptionPane;

import lombok.Setter;

import ru.selezneva.nftables.Controller.Operation;
import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Controller.Operations.CommandBuilder;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;
import ru.selezneva.nftables.View.Panel.ShowPanel.RulesShowPanel;


/**
 * Операции со списком правил.
 */
public class ListRuleOperation extends Operation {

    @Setter
    private RulesShowPanel rulesShowPanel;

    /**
     * Конструктор.
     */
    public ListRuleOperation() {
    }

    /**
     * Что сделать с правилом из списка.
     * @param operationType Тип операции
     */
    @Override
    public void doOperation(final OperationType operationType) {

        switch (operationType) {
            case DELETE_RULE: {
                String ruleNum = rulesShowPanel.getSelectedRuleNum();
                String ruleChain = rulesShowPanel.getSelectedRuleChain();
                if (ruleNum == null || ruleChain == null) {
                    JOptionPane.showMessageDialog(rulesShowPanel,
                            "<html> <h3>Ошибка при удалении правила!</h3>", "Правило для удаления не выбрано",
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
                   super.setCommandResult(CommandBuilder.buildDeleteRule(ruleNum, ruleChain));
                    int result = inputCommand();
                    if (result == 0) {
                        JOptionPane.showMessageDialog(rulesShowPanel,
                                "<html> <h3>Успешное удаление правила!</h3> <br> <h4>Созданная команда:</h4> "
                                        + super.getCommandResult(), "Результат удаления правила",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        StringBuilder errorMessage = new StringBuilder();
                        LinuxCommandExecutor.getInstance().getLastInputText().stream().forEach(x -> {
                            errorMessage.append(x).append(" ");
                        });
                        JOptionPane.showMessageDialog(rulesShowPanel,
                                "<html> <h3>Ошибка при удалении правила!</h3> <br> <h4>Созданная команда:</h4> "
                                        + super.getCommandResult() + " </br>"
                                        + " <h4> Вывод ошибки: </h4> " + errorMessage, "Результат создания правила",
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
