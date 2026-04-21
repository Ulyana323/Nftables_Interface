package ru.selezneva.iptables.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import lombok.Getter;
import lombok.Setter;
import ru.selezneva.iptables.Controller.Operations.enums.OperationType;

import java.io.IOException;

/**
 * Выполняющий операцию, связанную с созданием процесса Linux.
 */
public abstract class Operation {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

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
            logger.error("ERROR inputCommand" + e.getMessage());
            return -1;
        }
    }
}
