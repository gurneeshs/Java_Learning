package collection.JavaMapInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class JavaHashMap {
    public static void main(String[] args) {
        HashMap<String,Integer> hm = new HashMap<>();
        HashMap<String,Integer> hm1 = new HashMap<>(4);
        HashMap<String,Integer> hm2 = new HashMap<>(5,6);

        // Adding Elements
        hm.put("first",1);
        hm.put("second",2);

        System.out.println(hm);

        // Getting Elements
        System.out.println(hm.get("first"));
        Set<String> keys = hm.keySet();
        for(String i:keys){
            System.out.println(i + ": " + hm.get(i) );
        }

        Set<Map.Entry<String, Integer>> entries = hm.entrySet();
        for ( Map.Entry<String,Integer> entry : entries){
            System.out.println(entry.getKey().toUpperCase() + ": " + entry.getValue());
        }

        // Getting Key
        System.out.println(hm.containsKey("first"));
        System.out.println(hm.containsValue(2));

        // Other Methods
        System.out.println(hm.size());
        System.out.println(hm.isEmpty());


    }
}
