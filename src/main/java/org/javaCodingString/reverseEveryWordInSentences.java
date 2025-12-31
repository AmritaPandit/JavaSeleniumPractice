package org.javaCodingString;

public class reverseEveryWordInSentences {
    public static void main(String[] args) {
        String a="Java Bahot Tough Hai";
        String[] arr=a.split(" ");
        String c=" ";
        for(String s:arr){
           String reverse="";
            for(int i=s.length()-1;i>=0;i--){
                reverse=reverse+s.charAt(i);
            }
            c=c+reverse+" ";

        }
        System.out.println(c);





    }
}
