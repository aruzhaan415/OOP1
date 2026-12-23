public class Truck extends Vehicle {
    private final double capacity;
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(getBrand() + " truck: diesel engine rumbles.");
    }

    @Override
    public void stopEngine() {
        System.out.println(getBrand() + " truck: diesel engine shut down.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, Axles: " + numAxles);
    }
}
