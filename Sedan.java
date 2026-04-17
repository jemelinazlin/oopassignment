class Sedan extends Vehicle implements Automobile {

    Sedan(String name) {
        super(name);
    }

    public void start() {
        System.out.println("Sedan started");
    }

    public void honk() {
        System.out.println("Sedan honk");
    }

    void accelerate() {
        System.out.println("Sedan accelerating");
    }

    void stop() {
        System.out.println("Sedan stopped");
    }

    void gas() {
        System.out.println("Sedan refueling");
    }
}