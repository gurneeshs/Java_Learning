package Strings;

public class StringMethods {
    public static void stringMethods(){
        String str = "Hello World";

        System.out.println("Length: " + str.length());

        System.out.println("Char At: " + str.charAt(2));

        System.out.println(str.substring(7));

        System.out.println(str.substring(2, 5));

        System.out.println(str.indexOf("World"));

        System.out.println(str.equals("Hello, World!"));

        System.out.println(str.compareTo("Eello World"));



        char[] chars = str.toCharArray();




    }
    public static void main(String[] args){
        stringMethods();
    }
}
