package OOPS;

class Vehicle {
    Vehicle() {
        System.out.println("This is a Vehicle");
    }
}

// Single Inheritance
class FourWheeler extends Vehicle {
    FourWheeler() {
        System.out.println("4 Wheeler Vehicles");
    }
}

// MultiLevel Inheritance
class Car extends FourWheeler {
    Car() {
        System.out.println("This 4 Wheeler Vehicle is a Car");
    }
}

// Hierarchical Inheritance
class Bus extends FourWheeler {
    Bus() {
        System.out.println("This Vehicle is Bus");
    }
}

interface LandVehicle {
    default void landInfo() {
        System.out.println("This is a LandVehicle");
    }
}
interface WaterVehicle {
    default void waterInfo() {
        System.out.println("This is a WaterVehicle");
    }
}
// Multiple Inheritance
class AmphibiousVehicle implements LandVehicle, WaterVehicle {
    AmphibiousVehicle() {
        System.out.println("This is an AmphibiousVehicle");
    }
}
public class InheritanceExample {
}
