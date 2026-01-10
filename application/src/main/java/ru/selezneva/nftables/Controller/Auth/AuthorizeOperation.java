package ru.selezneva.nftables.Controller.Auth;

import ru.selezneva.nftables.Model.Root;

public class AuthorizeOperation implements Authorization{
    @Override
    public boolean Auth(Root root) {
        return false;
    }

}
