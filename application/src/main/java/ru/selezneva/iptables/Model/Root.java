package ru.selezneva.iptables.Model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import com.google.common.base.Preconditions;

import lombok.Getter;
import lombok.Setter;

import ru.selezneva.iptables.Controller.Operations.auth.AuthorizeStatus;


/**
 * Модель пользователя с правами root.
 */
public final class Root {
    private static AuthorizeStatus authorizeStatus = AuthorizeStatus.NON_AUTHORIZED;
    private static final Root INSTANCE = new Root();
    private final PropertyChangeSupport support = new PropertyChangeSupport(this);
    @Getter
    @Setter
    private String username;
    @Getter
    @Setter
    private String password;

    private Root() {
    }

    /**
     * Получить экземпляр.
     * @return Root
     */
    public static Root get() {
        Preconditions.checkState(INSTANCE != null);
        return INSTANCE;
    }

    /**
     * Добавить слушателя.
     * @param pcl PropertyChangeListener
     */
    public void addPropertyChangeListener(final PropertyChangeListener pcl) {
        support.addPropertyChangeListener(pcl);
    }

    /**
     * Проверка авторизован ли пользователь.
     * @return авторизован?
     */
    public boolean isAuthorized() {
        return authorizeStatus.equals(AuthorizeStatus.AUTHORIZED);
    }

    /**
     * Установить статус авторизации.
     * @param newAuthorizeStatus статус авторизации
     */
    public void setAuthorized(final AuthorizeStatus newAuthorizeStatus) {
        support.firePropertyChange("auth", authorizeStatus, newAuthorizeStatus);
        authorizeStatus = newAuthorizeStatus;
    }
}
