package collection.JavaListInterface;

import java.util.Stack;

public class JavaStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        // Push
        st.push(1);
        st.push(4);
        st.add(65);

        // Traversal
        for(int i=0;i<st.size();i++){
            System.out.print(st.get(i) + " ");
        }
        System.out.println();

        // Get
        System.out.println(st.peek());
        System.out.println(st.getFirst());
        System.out.println(st.getLast());

        // Pop
        System.out.println(st.pop());

        // Search
        System.out.println(st.search(4));


    }
}
