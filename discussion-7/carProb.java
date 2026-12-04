class Car {
    private String owner;
    private String brandName;
    private String serialNumber;
    private double fuel;          // litres
    private boolean running;

    Car(String owner, String brandName, String serialNumber, double fuel) {
        this.owner = owner;
        this.brandName = brandName;
        this.serialNumber = serialNumber;
        this.fuel = fuel;
        this.running = false;

    }

    void start() {
        if (fuel <= 0) {
            System.out.println(brandName + " cannot start: no fuel!");
        } else if (running) {
            System.out.println(brandName + " is already running.");
        } else {
            running = true;
            System.out.println(brandName + " started.");
        }
    }

    void stop() {
        if (running) {
            running = false;
            System.out.println(brandName + " stopped.");
        } else {
            System.out.println(brandName + " is already stopped.");
        }
    }

    double checkFuel() {
        System.out.println(brandName + " fuel level: " + fuel + " L");
        return fuel;
    }

    void display() {
        System.out.println(owner +" owns a " +brandName + " " +serialNumber);
    }
}

public class carProb {
    public static void main(String[] args) {
        Car C = new Car("Rahim", "Toyota", "JB-007", 50);

        C.display();
        System.out.println();
        C.start();
        C.checkFuel();
        C.stop();
    }
}
