package OOPS;

abstract class class1{
    abstract void turnOn();
    abstract void turnOff();
}
interface Shape{
    double calculateArea();
}
public class AbstractionExample extends class1 {
    @Override void turnOn(){
        System.out.println("Turned On");
    }
    @Override void turnOff(){
        System.out.println("Turned Off");
    }
}
class Circle implements Shape {
    private double r;    // radius

    // Constructor for Circle
    public Circle(double r) {
        this.r = r;
    }

    // Implementing the abstract method from the Shape interface
    public double calculateArea()
    {
        return Math.PI * r * r;
    }
}
class Rectangle implements Shape {
    private double length;
    private double width;

    // Constructor for Rectangle
    public Rectangle(double length, double width)
    {
        this.length = length;
        this.width = width;
    }

    // Implementing the abstract
    // method from the Shape interface
    public double calculateArea() {
        return length * width;
    }
}

class Main1{
    public static void main(String[] args){
        AbstractionExample obj = new AbstractionExample();
        obj.turnOn();

        Circle c = new Circle(5.0);
        Rectangle rect = new Rectangle(4.0, 6.0);

        System.out.println("Area of Circle: " + c.calculateArea());
        System.out.println("Area of Rectangle: " + rect.calculateArea());

    }
}