package ru.selezneva.nftables.Controller.Operations.chain;

import javax.swing.JOptionPane;

import ru.selezneva.nftables.Controller.Operation;
import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Controller.Operations.CommandBuilder;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;

import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.ChainCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;

/**
 * Операция с цепочками.
 */
public final class ChainOperation extends Operation {
    private UserChoiceDataConsumer consumer;
    private UserChoiceDataSupplier supplier;
    private Criteria criteria;
    private String titleResult;
    private String titleErrorResult;

    /**
     * Конструктор.
     * @param supplier источник данных пользовательского ввода
     */
    public ChainOperation(final UserChoiceDataSupplier supplier) {
        this.supplier = supplier;
    }

    @Override
    public void doOperation(final OperationType operationType) {
        analyzeDataAndMakeConfirm();
        switch (operationType) {
            case ADD_CHAIN: {
                super.setCommandResult(CommandBuilder.buildNewChain((ChainCriteriaParameter) criteria));
                titleResult = "Успешное создание цепочки!";
                titleErrorResult = "Ошибка при создании цепочки!";
                break;
            }
            case DELETE_CHAIN: {
                super.setCommandResult(CommandBuilder.buildDeleteChain((ChainCriteriaParameter) criteria));
                titleResult = "Успешное удаление цепочки!";
                titleErrorResult = "Ошибка при удалении цепочки!";
                break;
            }
            case RENAME_CHAIN: {
                break;
            }
            default:
                return;
        }
        int result = inputCommand();
        if (result == 0) {
            JOptionPane.showMessageDialog(/*(ChainCreateDialog)supplier*/null,
                    "<html> <h3>" + titleResult + "</h3> <br> <h4>Созданная команда:</h4> "
                            + super.getCommandResult() + " </br> </html>", "Результат",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            StringBuilder errorMessage = new StringBuilder();
            LinuxCommandExecutor.getInstance().getLastInputText().stream().forEach(x -> {
                errorMessage.append(x).append(" ");
            });
            JOptionPane.showMessageDialog(null,
                    "<html> <h3>" + titleErrorResult + "</h3> <br> <h4>Созданная команда:</h4> " + super.getCommandResult() + " </br>"
                            + " <h4> Вывод ошибки: </h4> " + errorMessage, "Результат создания правила",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void analyzeDataAndMakeConfirm() {
        this.consumer = supplier.gatherData();
        this.criteria = consumer.createCriteria();
    }

}
