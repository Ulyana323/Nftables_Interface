package ru.selezneva.iptables.Controller;

import ru.selezneva.iptables.Controller.Operations.enums.OperationType;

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
