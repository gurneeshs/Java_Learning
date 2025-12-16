package collection.JavaMapInterface;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

//class sortByQuantity implements Comparator<> {
//    public int compare(int a, int b){
//        return a-b;
//    }
//}

public class JavaTreeMap {
    public static void main(String[] args) {
        TreeMap<String,Integer> tm = new TreeMap<>();


        // Adding Elements
        tm.put("Orange",10);
        tm.put("Apple",20);
        tm.put("Banana",30);

//        tm.putFirst("Mango",40);
//        tm.putLast("Grapes",100);

        // Changing or Modifying Elements
        tm.put("Orange",20);

        // Removing Elements
        tm.remove("Orange");

        // Iterating Elements
        for(Map.Entry<String,Integer> ent : tm.entrySet()){
            String ky = ent.getKey();
            Integer val = ent.getValue();

            System.out.println(ky + " : " + val);
        }

        System.out.println(tm);
    }
}
