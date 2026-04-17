class SportsCar extends Vehicle implements Automobile {

    SportsCar(String name) {
        super(name);
    }

    public void start() {
        System.out.println("SportsCar started");
    }

    public void honk() {
        System.out.println("SportsCar loud honk!");
    }

    void accelerate() {
        System.out.println("SportsCar accelerating fast");
    }

    void stop() {
        System.out.println("SportsCar stopped");
    }

    void gas() {
        System.out.println("SportsCar refueling");
    }
}