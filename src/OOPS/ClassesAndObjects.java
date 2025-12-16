package OOPS;

public class ClassesAndObjects {
    public static void main(String[] args){
        Student defaultObject = new Student();
        Student obj1 = new Student(101,"Gurneesh");
        Student obj2 = new Student(obj1);

        printObject(defaultObject);
        printObject(obj1);
        printObject(obj2);

        // OBJECT CLASS METHODS

        // 1. toString()
        System.out.println("toString(): " + obj1.toString());

    }

    public static void printObject(Student obj){
        System.out.println("*************************************************");
        System.out.println("ID: " + obj.id);
        System.out.println("Name: " + obj.name);
        System.out.println("*************************************************");
        System.out.println();
    }
}

