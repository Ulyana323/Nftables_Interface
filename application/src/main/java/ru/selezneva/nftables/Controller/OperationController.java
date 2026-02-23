package ru.selezneva.nftables.Controller;

import ru.selezneva.nftables.Controller.Operations.enums.OperationType;

public interface OperationController {
    void operationDoing(OperationType operationType);
}
