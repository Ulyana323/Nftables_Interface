package ru.selezneva.iptables.Controller.Operations.auth;

import ru.selezneva.iptables.Model.Root;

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
