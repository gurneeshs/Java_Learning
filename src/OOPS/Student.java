package OOPS;

public class Student{

    int id;
    String name;

    //Default Constructor
    public Student(){
        this.id = 100;
        this.name = "Default";
    }

    // Parametrized Constructor
    public Student(int id, String name){
        this.id = id;
        this.name = name;
    }

    // Copy Constructor
    public Student(Student obj){
        this.id = obj.id;
        this.name = obj.name;
    }

}

