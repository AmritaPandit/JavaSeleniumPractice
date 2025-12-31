package org.javaCodingString;

public class CharacterOccuranceOfNumberduplicate {
    public static void main(String[] args) {
        String str1="Amrita Tiwari";
        int[] c=new int[256];
        for(char ch:str1.toCharArray()){
            c[ch]++;
        }

        for(int i=0;i<str1.length();i++){
            System.out.println(str1.charAt(i)+":"+(int) str1.charAt(i));
        }
        for(int i=0;i<c.length;i++){
            if(c[i]>0){
                System.out.println((char)i+":"+c[i]);
            }
        }
    }
}
