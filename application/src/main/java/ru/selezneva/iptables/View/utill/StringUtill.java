package ru.selezneva.iptables.View.utill;

import java.util.List;

/**
 * Утилитный класс для преобразования данных в строку.
 */
public final class StringUtill {
    private StringUtill() {

    }

    /**
     * Преобразование пароля с текстового поля ввода в строку.
     *
     * @param password пароль с формы
     * @return пароль в виде String
     */
    public static String parseFromPasswordTextField(final char[] password) {
        StringBuilder string = new StringBuilder();
        for (char c : password) {
            string.append(c);
        }
        return string.toString();
    }

    /**
     * Преобразование списка строк в строку.
     *
     * @param lst список
     * @return строка
     */
    public static String fromListToStr(final List<String> lst) {
        StringBuilder sb = new StringBuilder();
        for (String s : lst) {
            sb.append(s).append(" ");
        }
        return sb.toString();
    }
}
