package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayListPractice {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(6);
        list.add(1);
        list.add(3);

        /// To sort the list
        Collections.sort(list);
        System.out.println(list);



        /// converting to Array
//        Integer[] array = list.toArray(list.toArray(new Integer[0]));
//        for(int i=0;i<array.length;i++){
//            System.out.print(array[i]);
//        }


//        ArrayList<String> list = new ArrayList<>();
////        System.out.println(list.getClass().getName());
//        List<String> list1 = Arrays.asList("Monday", "Tuesday");
////        System.out.println(list1.getClass().getName());
//       String[] list2={"Monday", "Tuesday","Wednesday"};
//        List<String> list3 = Arrays.asList(list2);
////        System.out.println(list3.getClass().getName());
//        List<String> list4 = new ArrayList<>(list1);
//       list4.add("friday");
//        System.out.println(list4);
        //   System.out.println(list.size());
//        list.add("A");
//        list.add("B");
//        list.add("C");

//        System.out.println(list.get(2));
//        System.out.println(list.set(2, String.valueOf('D')));
//        System.out.println(list);
        //        System.out.println(list);
        //        if(list.isEmpty()){
        //            System.out.println("Empty");
        //        }
        //        else {
        //            System.out.println("Not Empty");
        //        }
    }
}
