package org.javaCodingString;

import java.util.Locale;

public class CapitalizeFirstLetterOfEachWord {
    public static void main(String[] args) {
        String a = "java bahot tough hai bhai";
        String[] b = a.split(" ");
        String c = "";
        for (String str : b) {
            String d = str.substring(0,1).toUpperCase() + str.substring(1);
            c += d + " ";
        }
        System.out.println(c);
    }




}
