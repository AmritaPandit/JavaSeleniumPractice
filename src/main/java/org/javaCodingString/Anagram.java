package org.javaCodingString;

import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String a = "Listen";
        String b = "Silent";
        String c = a.toLowerCase().replaceAll("\\s","");
        String d = b.toLowerCase().replaceAll("\\s","");
        if(c.length()!=d.length()) {
            System.out.println("Not Anagram");
        }
        char[] a1 = c.toCharArray();
        char[] a2 = d.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        if(Arrays.equals(a1,a2)) {
            System.out.println("Anagram");
        }else{
            System.out.println("Not Anagram");
        }

        }
}
