package ru.selezneva.nftables.Controller;

import ru.selezneva.nftables.Controller.Operations.enums.OperationType;

public interface DoOperation {
     void doOperation(OperationType operationType);
}
