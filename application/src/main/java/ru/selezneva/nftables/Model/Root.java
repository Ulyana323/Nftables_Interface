package ru.selezneva.nftables.Model;

import ru.selezneva.nftables.Controller.Auth.AuthorizeStatus;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class Root {
    private PropertyChangeSupport support= new PropertyChangeSupport(this);
    private static AuthorizeStatus authorizeStatus=AuthorizeStatus.NON_AUTHORIZED;

    private  String username;
    private String password;

    private Root(){}
    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        support.addPropertyChangeListener(pcl);
    }

    public void removePropertyChangeListener(PropertyChangeListener pcl) {
        support.removePropertyChangeListener(pcl);
    }

    public void setAuthorized(AuthorizeStatus newAuthorizeStatus) {
        support.firePropertyChange("auth", this.authorizeStatus, newAuthorizeStatus);
        this.authorizeStatus=newAuthorizeStatus;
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

    public boolean isAuthorized()
    {
        return authorizeStatus.equals(AuthorizeStatus.AUTHORIZED);
    }

    public Root setUsername(String username) {
        this.username = username;
        return this;
    }
    private static class Holder {
        static final Root I = new Root();
    }

    public static Root get() { return Root.Holder.I; }
}
