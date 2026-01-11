package ru.selezneva.nftables.View.utill;

public class StringUtill {

    public static String parseFromPasswordTextField(char[] password) {
        StringBuilder string = new StringBuilder();
        for (char c : password) {
            string.append(c);
        }
        return string.toString();
    }
}
