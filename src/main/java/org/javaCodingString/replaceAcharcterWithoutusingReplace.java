package org.javaCodingString;

public class replaceAcharcterWithoutusingReplace {
    public static void main(String[] args) {
        String a="amrita";
        char oldChar='a';
        char newChar='0';

        char[] c=a.toCharArray();
        for(int i=0;i<c.length;i++){
            if(c[i]==oldChar){
                c[i]=newChar;
            }
        }
       for(int i=0;i<c.length;i++){
           System.out.print(c[i]);
       }
    }
}
