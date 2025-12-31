package org.javaCodingString;

public class Day1_ReverseString {
    public static void main(String[] args) {
        String a="Amrita";
        String b="";
//        char[] arr=abc.toCharArray();
//        System.out.println(arr.length);
//        System.out.println("Reversed String:");
//       for (int i=arr.length-1;i>=0;i--){
//           System.out.print(arr[i]);
//       }
        //second method

        for(int i=a.length()-1;i>=0;i--){
//            System.out.print(abc.charAt(i));
            b+=a.charAt(i);
        }
        System.out.println(b);
        System.out.println(a==b);
        System.out.println(a.hashCode());
        System.out.println(b.hashCode());
        System.out.println(System.identityHashCode(a));
        System.out.println(System.identityHashCode(b));

    }
}
