package java8;

interface Vehicle {
    void start();

    // Default methods let us add new features to interfaces without forcing
    // every existing implementation class to break and override it.
    default void honk() {
        System.out.println("Beep beep!");
    }

    // Static methods in interfaces are great for utility/helper logic
    // that belongs to the interface itself, not a specific object.
    static boolean isSpeedValid(int speed) {
        return speed >= 0 && speed <= 200;
    }
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car engine started.");
    }

    // We could override honk() here if we wanted, or just keep the default.
}

public class InterfaceMethodsDemo {
    public static void main(String[] args) {
        Vehicle myCar = new Car();
        myCar.start();
        myCar.honk(); // Calls the default implementation from Vehicle

        // Static interface methods are always called on the interface name
        System.out.println("Is 120 km/h valid? " + Vehicle.isSpeedValid(120));
    }
}

