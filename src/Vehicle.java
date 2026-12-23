public abstract class Vehicle {
    private final String brand;
    protected final int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    protected String getBrand() {
        return brand;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void displayDriver() {
        if (driver == null) {
            System.out.println("No driver assigned.");
        } else {
            driver.displayDriverInfo();
        }
    }
    String typeName() {
        return getClass().getSimpleName();
    }
}
