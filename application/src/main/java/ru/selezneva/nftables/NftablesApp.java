package ru.selezneva.nftables;

import ru.selezneva.nftables.Controller.Auth.AuthorizeService;
import ru.selezneva.nftables.Model.Root;

import javax.swing.*;
import java.io.IOException;
import java.net.Authenticator;

public final class NftablesApp {
    public static void main(String[] args) throws IOException, InterruptedException {
        GUIConctructor guiConctructor = new GUIConctructor();
        SwingUtilities.invokeLater(guiConctructor);
        //CommandExecutor commandExecutor= new CommandExecutor();
       // AuthorizeService authorizeService= new AuthorizeService();
       // authorizeService.Auth(new Root("user","mermaid"));
       // commandExecutor.executeSudoCommand("adduser","y2");
        //commandExecutor.executeCommand("adduser","y1");
   }
}