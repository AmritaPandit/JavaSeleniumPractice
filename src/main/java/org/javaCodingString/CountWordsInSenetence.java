package org.javaCodingString;

public class CountWordsInSenetence {
    public static void main(String[] args) {
        String s="Java se   Dimag Kharab ho gaya hai";
        String[] arr=s.split("\\s+");
        int count=0;
        for(String str:arr){
            if(!str.isEmpty()){
                count++;
            }
        }
        System.out.println(count);
    }
}
