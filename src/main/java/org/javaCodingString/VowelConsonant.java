package org.javaCodingString;

public class VowelConsonant {
    public static void main(String[] args) {
        String  str1="Amrita Tiwari";
        String  str2=str1.replaceAll(" ","").toLowerCase();
        int Vowelcount =0; int consonantCount=0;
        for(int i=0;i<str2.length();i++){
            char ch=str2.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='u' || ch=='o'){
              Vowelcount++;
            }
            else{
                consonantCount++;
            }
        }
        System.out.println(Vowelcount);
        System.out.println(consonantCount);
    }
}
