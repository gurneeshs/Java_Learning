package Operators;

public class Shift {
    public static void shiftOperations(){
        int a = 10;

        // Using left shift
        System.out.println("a<<1 : " + (a << 1));

        // Using right shift
        System.out.println("a>>1 : " + (a >> 1));
    }
    public static void main(String[] args){
        shiftOperations();
    }
}
