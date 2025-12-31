package org.javaCodingString;

import java.util.HashMap;
import java.util.Map;

public class CharacterOccuranceSecondMethod {
    public static void main(String[] args) {
        String s1="AmritaTiwari";
        Map<Character,Integer> map=new HashMap<>();
        for(char c:s1.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
//      for(Map.Entry<Character,Integer> entry:map.entrySet()){
//          if(entry.getValue()>1){
//              System.out.println(entry.getKey()+" "+entry.getValue());
//          }
        System.out.println(map.keySet());
        for(char c1:map.keySet()){
            System.out.println(c1+" "+map.get(c1));
        }
      }
    }

