package collection.JavaListInterface;

import java.util.Arrays;
import java.util.LinkedList;

public class JavaLinkedList {
    public static void main(String[] args){

        LinkedList<Integer> llist = new LinkedList<>();
        LinkedList<String> animals = new LinkedList<>(Arrays.asList("Cat","Dog","Elephant"));
        LinkedList<String> animalsToRemove = new LinkedList<>(Arrays.asList("Cat", "Elephant"));

        // Adding Elements
        llist.add(1);
        llist.add(3);
        llist.add(2);
        llist.add(5);
        llist.addFirst(10); // O(1)
        llist.addLast(30); // O(1)
        llist.add(2,45); // O(n) T.C


        // Getting Elements
        System.out.println(llist.get(2));
        System.out.println(llist.getFirst());
        System.out.println(llist.getLast());
        for (int el:llist){
            System.out.print(el + " ");
        }
        System.out.println();

        // Remove
        llist.removeFirst();
        llist.removeLast();
        llist.removeIf(x -> x%2 ==0);
        llist.remove(Integer.valueOf(10));
        animals.removeAll(animalsToRemove);

        // Updating Elements
        llist.set(0,4521);

        // Other Methods
        System.out.println("Peek: " + llist.peek());
        System.out.println("Peek First: " + llist.peekFirst());
        System.out.println("Peek Last: " + llist.peekLast());





    }
}
