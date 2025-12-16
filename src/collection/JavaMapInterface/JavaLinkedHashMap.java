package collection.JavaMapInterface;

import java.util.LinkedHashMap;
import java.util.Map;

class LRUCashe<K,V> extends LinkedHashMap<K,V>{
    private int capacity;

    public LRUCashe(int capacity){
        super(capacity,.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}

public class JavaLinkedHashMap {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> lhsm = new LinkedHashMap<>();
        LinkedHashMap<String, Integer> lhsm1 = new LinkedHashMap<>(4);
        LinkedHashMap<String, Integer> lhsm2 = new LinkedHashMap<>(4,2.5f);
        LinkedHashMap<String, Integer> lhsm3 = new LinkedHashMap<>(4,2,true);

        lhsm.put("Orange",2);
        lhsm.put("Apple",4);
        lhsm.put("Guava",6);

        lhsm.putFirst("Banana",3);
        lhsm.putLast("lichi",4);

        lhsm.put("Banana",10);
        lhsm.putIfAbsent("Banana",456);

        System.out.println(lhsm);

    }
}
