package OOPS;

public class ObjectClassMethods {
    public static void main(String[] args){
        Student obj1 = new Student(101, "Gurneesh");
        Student obj2 = new Student(obj1);
        Student obj3 = new Student();

        //1. toString() Method:
        System.out.println(obj1.toString()); //We can also override this in student class

        // 2. hashCode() Method:
        System.out.println(obj1.hashCode()); //It can also be overridden

        // 3. equals(Object obj) Method:
        // This can also be overridden
        System.out.println(obj1.equals(obj2));
        System.out.println(obj1.equals(obj3));

        // 4. getClass Method:
        System.out.println(obj1.getClass());



    }

}
