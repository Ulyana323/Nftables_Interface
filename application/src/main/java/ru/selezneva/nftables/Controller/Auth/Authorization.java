package ru.selezneva.nftables.Controller.Auth;

import ru.selezneva.nftables.Model.Root;

import java.io.IOException;

public interface Authorization {
    boolean Auth(Root root) throws IOException;
}
