package ru.selezneva.nftables.Controller;

import lombok.Getter;
import lombok.Setter;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;

import java.io.IOException;

/**
 * Выполняющий операцию, связанную с созданием процесса Linux.
 */
public abstract class Operation {

    @Getter
    @Setter
    private String commandResult;

    /**
     * Выполнение операции.
     * @param operationType Тип операции
     */
    public abstract void doOperation(OperationType operationType);

    /**
     * Ввод собранной команды.
     *
     * @return код выполнения
     */
    protected int inputCommand() {
        try {
            LinuxCommandExecutor executor = LinuxCommandExecutor.getInstance();
            return executor.execute(commandResult.split(" "));
        } catch (IOException e) {
            System.out.println("ERROR inputCommand" + e.getMessage());
            return -1;
        }
    }
}
