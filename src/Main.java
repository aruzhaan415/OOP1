public class Main {
    public static void main(String[] args) {
        Driver aigerim = new Driver("Aigerim S.", "KZ-102938");
        Driver daniyar = new Driver("Daniyar T.", "KZ-564738");

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Ural", 2019, true);
        Truck truck = new Truck("KamAZ", 2020, 15.0, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2024, 4, 75);

        car.setDriver(aigerim);
        motorcycle.setDriver(daniyar);
        truck.setDriver(aigerim);

        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        for (Vehicle vehicle : vehicles) {
            System.out.println("=== " + vehicle.typeName() + " ===");
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriver();
            System.out.println();
        }
    }
}