class Motorcycle extends Vehicle {

    Motorcycle(String name) {
        super(name);
    }

    void accelerate() {
        System.out.println("Motorcycle accelerating");
    }

    void stop() {
        System.out.println("Motorcycle stopped");
    }

    void gas() {
        System.out.println("Motorcycle refueling");
    }
}