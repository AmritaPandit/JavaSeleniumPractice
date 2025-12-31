package org.javaCodingString;

public class duplicate_characters {
    public static void main(String[] args) {
        String s1="Amrita";
        String s2=s1.toLowerCase();
        int[] ch=new int[256];
        int count=0;
        char[] ch1= new char[s2.length()];
        for(char c:s2.toCharArray()){
            ch[c]++;
        }

        for(int i=0;i<ch.length;i++){
            if(ch[i]>0){
                System.out.println((char)i+":"+ch[i]);
                if(ch[i]>=2){
                    ch1[count]=(char)i;
                    count++;
                }
            }
        }
       for(int i=0;i< ch1.length;i++){
           System.out.print(ch1[i]);
       }

    }
}
