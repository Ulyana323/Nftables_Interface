package ru.selezneva.iptables.Controller.Operations.auth;

import ru.selezneva.iptables.Controller.LinuxCommandExecutor;
import ru.selezneva.iptables.Controller.Parsing.InterfacesParcer;
import ru.selezneva.iptables.Model.Root;

import java.io.IOException;

/**
 * Операция авторизации.
 */
public class AuthorizeOperation implements Authorization {
    /**
     * .
     */
    public AuthorizeOperation() {
    }

    /**
     * Выполнить попытку авторизации.
     */
    @Override
    public void doAuth(final Root root) throws IOException {
        LinuxCommandExecutor commandExecutor = LinuxCommandExecutor.getInstance();
        if ((commandExecutor.authAsRoot(root.getPassword()))) {
            root.setAuthorized(AuthorizeStatus.AUTHORIZED);
        } else {
            root.setAuthorized(AuthorizeStatus.ERROR_WHILE_AUTHORIZING);
        }
        root.setAuthorized(AuthorizeStatus.NON_AUTHORIZED);
        InterfacesParcer interfacesParcer = new InterfacesParcer();
        interfacesParcer.parse();
        System.out.println("авторизация : " + commandExecutor.execute(root.getPassword()));
    }
}
