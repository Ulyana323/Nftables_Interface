package ru.selezneva.iptables.Model;

import java.util.EnumMap;

import lombok.Getter;
import lombok.Setter;

/**
 * Модель критерии - сопоставления пораметров с введенными пользователем значениями.
 * @param <T> тип параметров
 */
public abstract class Criteria<T extends Enum<T>> {
    @Getter
    @Setter
    private EnumMap<T, String> paramerers;

    protected Criteria() {
    }

    protected abstract void addParameter(Enum<T> criteria, String value);

    /**
     * Вывод всех параметров со значениями.
     */
    public void printParams() {
        for (Object key : paramerers.keySet()) {
           // System.out.print(key.toString() + ": ");
            //System.out.println(paramerers.get(key));
        }
    }

    /**
     * Получить значение парамеира по ключу.
     * @param key ключ.
     * @return значение параметра в строке
     */
    public String getParameterValue(final Object key) {
        return paramerers.get(key);
    }

}
