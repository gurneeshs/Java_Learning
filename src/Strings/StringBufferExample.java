package Strings;

public class StringBufferExample {
    public static void stringBufferExample(){
        StringBuffer sb1 = new StringBuffer();
        sb1.append("Hello");
        System.out.println("Default Constructor: " + sb1);

        // 2. Using constructor with specified capacity
        StringBuffer sb2 = new StringBuffer(10);
        sb2.append("Java Programming");
        System.out.println("With Capacity 10: " + sb2);

        // 3. Using constructor with String
        StringBuffer sb3 = new StringBuffer("Welcome");
        sb3.append(" to Java");
        System.out.println("With String: " + sb3);

        // METHODS
        sb1.insert(2,"Java");
        System.out.println(sb1);

        sb1.replace(2,3,"h");
        System.out.println(sb1);

        sb1.delete(2,5);
        System.out.println(sb1);

        System.out.println(sb1.reverse());

        System.out.println(sb1.capacity());

        char ch = sb1.charAt(1);
        System.out.println(ch);

        sb1.setCharAt(0,'G');
        System.out.println(sb1);

        System.out.println("Substring: " + sb1.substring(0,5));

        sb1.deleteCharAt(0);
        System.out.println(sb1);


    }
    public static void main(String[] args){
        stringBufferExample();
    }
}
