package ru.selezneva.nftables.Controller.Operations.auth;

import ru.selezneva.nftables.Model.Root;

import java.io.IOException;

/**
 * Умеющий проводить авторизацию.
 */
public interface Authorization {
    /**
     * Метод авторизации.
     * @param root
     * @throws IOException
     */
    void doAuth(Root root) throws IOException;
}
