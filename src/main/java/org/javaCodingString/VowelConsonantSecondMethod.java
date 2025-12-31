package org.javaCodingString;

import java.util.ArrayList;
import java.util.List;

public class VowelConsonantSecondMethod {
    public static void main(String[] args) {
        String str1 = "Amrita Tiwari";
        String str2 = str1.replace(" ","").toLowerCase();
        String str3 = "aeiou";
        int vowelCount = 0; int consonantCount = 0;
        List<Character> list = new ArrayList<>();
        for(char c:str3.toCharArray()){
            list.add(c);
        }
        System.out.println(list.size());
        System.out.println(list);

        for(int i=0;i<str2.length();i++){
            if(list.contains(str2.charAt(i))){
                System.out.print(str2.charAt(i));
                vowelCount++;
            }

        }
        for(int i=0;i<str2.length();i++){
            if(!list.contains(str2.charAt(i))){
                System.out.print(str2.charAt(i));
                consonantCount++;
            }

        }

        System.out.println("\n"+vowelCount);
        System.out.println(consonantCount);
    }
}
