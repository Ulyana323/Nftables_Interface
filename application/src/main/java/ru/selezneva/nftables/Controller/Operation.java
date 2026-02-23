package ru.selezneva.nftables.Controller;

import lombok.Setter;
import ru.selezneva.nftables.Controller.Operations.enums.OperationType;

import java.io.IOException;

public abstract class Operation {
    protected String commandResult;

    public abstract void doOperation(OperationType operationType);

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
