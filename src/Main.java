public class Main {
    public static void main(String[] args) {

        Car car = new Car("2022 Blue Ferrari 296 GTS");
        runRace(car);

        System.out.println("---------------------------------------");

        Car ferrari = new GasPoweredCar("2022 Blue Ferrari 296 GTS", 16.0, 6);
        runRace(ferrari);

    }

    public static void runRace(Car car) {

        car.startEngine();
        car.drive();
    }
}
