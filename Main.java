public class Main {
    public static void main(String[] args) {

        Sedan car = new Sedan("Toyota");

        car.start();
        car.honk();

        // Overriding
        car.accelerate();

        // Overloading
        car.accelerate(20);

        car.stop();
        car.gas();
    }
}