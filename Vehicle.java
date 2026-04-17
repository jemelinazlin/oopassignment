abstract class Vehicle {
    String name;

    Vehicle(String name) {
        this.name = name;
    }

    abstract void accelerate();
    abstract void stop();
    abstract void gas();

    // Overloaded method
    void accelerate(int speed) {
        System.out.println(name + " accelerates by " + speed);
    }
}