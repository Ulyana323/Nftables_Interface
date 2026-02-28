package ru.selezneva.nftables.Controller.Operations.auth;

import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Controller.Parsing.InterfacesParcer;
import ru.selezneva.nftables.Model.Root;

import java.io.IOException;

public class AuthorizeOperation implements Authorization{
    public AuthorizeOperation() {
    }

    /**
     */
    @Override
    public void doAuth(Root root) throws IOException {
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
