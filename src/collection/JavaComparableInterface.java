package collection;

import OOPS.Student;

import java.util.ArrayList;
import java.util.Comparator;

class NewStudent implements Comparable<NewStudent>{

    int id;
    String name;

    NewStudent(int id, String name){
        this.id = id;
        this.name = name;

    }

    @Override
    public int compareTo(NewStudent o) {
        return (id - o.id);
    }
}

public class JavaComparableInterface {
    public static void main(String[] args) {
        ArrayList<NewStudent> arr = new ArrayList<>();


        arr.add(new NewStudent(102,"Gurneesh"));
        arr.add(new NewStudent(103,"Harsh"));
        arr.add(new NewStudent(101,"Gurneesh"));
        arr.add(new NewStudent(100,"Harsh"));

        arr.sort(null);
        for(NewStudent std:arr){
            System.out.println(std.id + " " + std.name);
        }
    }
}
