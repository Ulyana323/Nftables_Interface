package ru.selezneva.nftables.Controller.Auth;

import ru.selezneva.nftables.Controller.LinuxCommandExecutor;
import ru.selezneva.nftables.Controller.Parsing.InterfacesParcer;
import ru.selezneva.nftables.Design.enums.AuthorizeStatus;
import ru.selezneva.nftables.Model.Root;

import java.io.IOException;

public class AuthorizeService {
    public static void Auth(Root root) throws IOException, InterruptedException {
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
