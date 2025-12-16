package collection.JavaListInterface;

import java.util.Arrays;
import java.util.Vector;

public class JavaVector {
    public static void main(String[] args){


        Vector<Integer> v = new Vector<>();
        Vector<Integer> v1 = new Vector<>(5);
        Vector<Integer> v2 = new Vector<>(5,4);
        Vector<Integer> v3 = new Vector<>(Arrays.asList(2,3,4));


        // Capacity
        System.out.println(v.capacity());

        // Adding Element
        v.add(4);
        v.add(1,545);

        // Getting
        System.out.println(v.get(0));
        System.out.println(v.getFirst());
        System.out.println(v.getLast());

        // Setting
        v.set(1,452);

        // Traversal
        for (int i=0;i<v.size();i++){
            System.out.print(v.get(i) + " ");
        }
        System.out.println();

        System.out.println(v.isEmpty());
        System.out.println(v.contains(452));

        v.clear();





    }
}
