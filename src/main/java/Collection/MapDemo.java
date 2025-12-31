package Collection;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class MapDemo {
    public static void main(String[] args) {
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"Amrita");
        map.put(2,"Shivam");
        map.put(3,"Ayush");
        map.put(4,"Swapnil");
//        Set<Map.Entry<Integer, String>> entries = map.entrySet();
//        for(Map.Entry<Integer, String> entry:entries){
//            System.out.println(entry.getKey()+"->"+entry.getValue());
//
//        }
        Set<Integer> entry1 = map.keySet();
        for(Integer key:entry1){
            System.out.println(key+"->"+map.get(key).toUpperCase());

        }
    }
}
