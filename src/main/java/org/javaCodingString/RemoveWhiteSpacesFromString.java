package org.javaCodingString;

public class RemoveWhiteSpacesFromString {
    public static void main(String[] args) {
        String a="Hello World Good Morning" ;
//        System.out.println(b);
        //Second Method
        String[] arr=a.split(" ");
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
        System.out.println(String.join("",arr));
    }
}
