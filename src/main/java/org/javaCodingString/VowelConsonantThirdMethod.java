package org.javaCodingString;

public class VowelConsonantThirdMethod {
    public static void main(String[] args) {
        String a="Amrita Tiwari";
        String b=a.replace(" ","").toLowerCase();
          int c=b.length();
        System.out.println(c);
        int count=0;
        int gg =b.length()-1;
        char[] d=new char[c];
        System.out.println(d.length);
        for(int i=0;i<b.length();i++){
            char c1=b.charAt(i);
            if(c1=='a' || c1=='e' || c1=='i' || c1=='o' || c1=='u'){
                d[count]=c1;
                count++;
            }
            else{
                d[gg]=c1;
                gg--;
            }
        }
       for(int i=0;i<d.length;i++){
           System.out.print(d[i]);
       }
    }
}
