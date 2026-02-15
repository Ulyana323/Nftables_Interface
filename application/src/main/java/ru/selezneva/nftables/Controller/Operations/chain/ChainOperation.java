package ru.selezneva.nftables.Controller.Operations.chain;

import ru.selezneva.nftables.Controller.DoOperation;
import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Controller.Operations.CommandBuilder;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;
import ru.selezneva.nftables.Model.Criteria;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.ChainCriteriaWithParameter;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataConsumer;
import ru.selezneva.nftables.Model.criteria.interfaces.UserChoiceDataSupplier;

import javax.swing.*;
import java.io.IOException;


public class ChainOperation implements DoOperation {
    private UserChoiceDataConsumer consumer;
    private UserChoiceDataSupplier supplier;
    private Criteria criteria;

    private String commandResult;
    private String titleResult;
    private String titleErrorResult;

    public ChainOperation(UserChoiceDataSupplier supplier) {
        this.supplier = supplier;
    }

    @Override
    public void doOperation(OperationType operationType) {
        analyzeDataAndMakeConfirm();
        switch (operationType) {
            case ADD_CHAIN: {
                commandResult = CommandBuilder.buildNewChain((ChainCriteriaWithParameter) criteria);
                titleResult = "Успешное создание цепочки!";
                titleErrorResult = "Ошибка при создании цепочки!";
                break;
            }
            case DELETE_CHAIN: {
                commandResult = CommandBuilder.buildDeleteChain((ChainCriteriaWithParameter) criteria);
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
                    "<html> <h3>" + titleResult + "</h3> <br> <h4>Созданная команда:</h4> " + commandResult + " </br> </html>", "Результат",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            StringBuilder errorMessage = new StringBuilder();
            LinuxCommandExecutor.getInstance().getLastInputText().stream().forEach(x -> {
                errorMessage.append(x).append(" ");
            });
            JOptionPane.showMessageDialog(null,
                    "<html> <h3>" + titleErrorResult + "</h3> <br> <h4>Созданная команда:</h4> " + commandResult + " </br>" +
                            " <h4> Вывод ошибки: </h4> " + errorMessage, "Результат создания правила",
                    JOptionPane.ERROR_MESSAGE);
        }
    }


    private void analyzeDataAndMakeConfirm() {
        this.consumer = supplier.gatherData();
        this.criteria = consumer.createCriteria();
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
}
