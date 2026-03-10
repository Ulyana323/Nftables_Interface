package ru.selezneva.nftables.Controller;

import ru.selezneva.nftables.Controller.Operations.enums.OperationType;

/**
 * Выполняет операцию, будучи контроллером.
 */
public interface OperationController {
    /**
     * Выполнение операции.
     * @param operationType тип операции
     */
    void operationDoing(OperationType operationType);
}
