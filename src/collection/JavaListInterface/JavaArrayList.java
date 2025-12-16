package collection.JavaListInterface;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

class MyComparator implements Comparator<Integer>{

    @Override
    public int compare(Integer o1, Integer o2) {
        return o2-o1;
    }
}
class StringLengthComparator implements Comparator<String>{

    @Override
    public int compare(String o1, String o2) {
        return o2.length() - o1.length(); // descending order
    }
}

public class JavaArrayList {
    public static void main(String[] args){

        // Defining Int ArrayList
        Integer[] arr1 = {2,3,4};
        ArrayList<Integer> arr = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>(Arrays.asList(arr1));
        ArrayList<String> strList = new ArrayList<>();



        // Insertion
        arr.add(50);
        arr.add(60);
        arr.add(70);
        arr.add(1,124);

        strList.add("hi");
        strList.add("hfdk");
        strList.add("u");
        strList.add("fdsafa");


        // Traversal
        for(int i=0;i<arr.size();i++){
            System.out.print(arr.get(i) + " ");
        }
        System.out.println();
        for(int x:arr){
            System.out.print(x + " ");
        }
        System.out.println();

        // Size
        System.out.println("Size: " + arr.size());

        // Get
        System.out.println("Get: " + arr.get(0));
        System.out.println("Get First: " + arr.getFirst());
        System.out.println("Get Last" + arr.getLast());

        // Contains
        System.out.println("Contains: " + arr.contains(60));
        System.out.println("Contains: " + arr.contains(950));

        // isEmpty
        System.out.println("isEmpty: " + arr.isEmpty());

        // index of
        System.out.println("index of: " + arr.indexOf(70));
        System.out.println("index of: " + arr.indexOf(856));

        // set
        arr.set(2,450);

        // Sorting
        Collections.sort(arr);
        arr.sort(null);
        arr.sort(new MyComparator());

//        Collections.sort(strList, new StringLengthComparator());
        Collections.sort(strList, ((a,b) -> b.length() - a.length())); // using lambda expression
        for(String str:strList){
            System.out.print(str + " ");
        }
        System.out.println();

        for(int i=0;i<arr.size();i++){
            System.out.print(arr.get(i) + " ");
        }
        System.out.println();

        // remove
        arr.removeFirst();
        arr.removeLast();
        arr.remove(0);
        arr.remove(Integer.valueOf(60)); // removing particular element
        System.out.println(arr.size());

        // Sorting
        Collections.sort(arr);
        arr.sort(null);
        arr.sort(new MyComparator());






    }
}
