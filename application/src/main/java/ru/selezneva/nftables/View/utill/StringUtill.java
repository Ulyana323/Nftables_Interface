package ru.selezneva.nftables.View.utill;

import java.util.List;

public class StringUtill {

    public static String parseFromPasswordTextField(char[] password) {
        StringBuilder string = new StringBuilder();
        for (char c : password) {
            string.append(c);
        }
        return string.toString();
    }

    public static String fromListToStr(List<String> lst) {
        StringBuilder sb = new StringBuilder();
        for (String s : lst) {
            sb.append(s).append(" ");
        }
        return sb.toString();
    }
}
