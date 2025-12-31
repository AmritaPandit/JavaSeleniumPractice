package org.javaCodingString;

public class RemoveSpecialCharacter {
    public static void main(String[] args) {
        String a = "amrita@123##%";
        //String b = "";
//        char[] arr=a.toCharArray();
//        for (char c:arr){
//            if(Character.isDigit(c)){
////                System.out.print("\nDigit  "+c);
//            } else if (Character.isLetter(c)) {
////                System.out.print("\nLetter  "+c);
//            }
//            else{
//                System.out.print("\nSpecialCharacter  "+c);
//            }
//        }

        // Second Method..........
//      for(int i=0;i<a.length();i++){
//          char ch=a.charAt(i);
//          int ascii=(int)ch;
////          System.out.println(ascii);
//          if(ascii>=65&&ascii<=90 || ascii>=97&&ascii<=122 || ascii>=48&&ascii<=57 ||ascii==32){
////              System.out.println("character:: "+(char)ascii);
//              b=b+(char)ascii;
//
//          }
//      }
//      System.out.println(b);
//    }

        // Third Method............

        String c=a.replaceAll("[^a-zA-Z0-9 ]","");
        System.out.println(c);

    }
}
