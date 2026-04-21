package ru.selezneva.iptables.Controller.Operations.auth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.LinuxCommandExecutor;
import ru.selezneva.iptables.Controller.Parsing.InterfacesParcer;
import ru.selezneva.iptables.Model.Root;

import java.io.IOException;

/**
 * Операция авторизации.
 */
public class AuthorizeOperation implements Authorization {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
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
        logger.info("авторизация : " + commandExecutor.execute(root.getPassword()));
    }
}
