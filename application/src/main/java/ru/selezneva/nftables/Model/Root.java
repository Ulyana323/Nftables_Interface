package ru.selezneva.nftables.Model;

import com.google.common.base.Preconditions;
import ru.selezneva.nftables.Controller.Operations.auth.AuthorizeStatus;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class Root {
    private PropertyChangeSupport support = new PropertyChangeSupport(this);
    private static AuthorizeStatus authorizeStatus = AuthorizeStatus.NON_AUTHORIZED;
    private static Root instance = new Root();

    private String username;
    private String password;

    private Root() {
    }

    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        support.addPropertyChangeListener(pcl);
    }

    public void setAuthorized(AuthorizeStatus newAuthorizeStatus) {
        support.firePropertyChange("auth", this.authorizeStatus, newAuthorizeStatus);
        this.authorizeStatus = newAuthorizeStatus;
    }

    public String getPassword() {
        return password;
    }

    public Root setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getUsername() {
        return username;
    }

    public boolean isAuthorized() {
        return authorizeStatus.equals(AuthorizeStatus.AUTHORIZED);
    }

    public Root setUsername(String username) {
        this.username = username;
        return this;
    }

    public static Root get() {
        Preconditions.checkState(instance != null);
        return instance;
    }
}
