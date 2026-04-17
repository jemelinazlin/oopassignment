class Bus extends Vehicle {

    Bus(String name) {
        super(name);
    }

    void accelerate() {
        System.out.println("Bus accelerating slowly");
    }

    void stop() {
        System.out.println("Bus stopped");
    }

    void gas() {
        System.out.println("Bus refueling");
    }
}