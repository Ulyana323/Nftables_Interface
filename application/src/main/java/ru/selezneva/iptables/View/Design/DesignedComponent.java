package ru.selezneva.iptables.View.Design;

import javax.swing.JComponent;

/**
 * Умеющий создавать кастомный компонент.
 */
public interface DesignedComponent {
    /**
     * Сбилдить компонент.
     * @return JComponent
     */
    JComponent build();
}
