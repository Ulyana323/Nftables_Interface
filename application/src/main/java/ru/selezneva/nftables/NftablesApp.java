package ru.selezneva.nftables;

import ru.selezneva.nftables.Controller.CommandExecutor;

import javax.swing.*;
import java.io.IOException;

public final class NftablesApp {
    public static void main(String[] args) throws IOException, InterruptedException {
        GUIConctructor guiConctructor = new GUIConctructor();
        SwingUtilities.invokeLater(guiConctructor);
        CommandExecutor commandExecutor= new CommandExecutor();
        commandExecutor.authAsRoot("mermaid");
        commandExecutor.executeSudoCommand("adduser","y2");
        //commandExecutor.executeCommand("adduser","y1");
   }
}