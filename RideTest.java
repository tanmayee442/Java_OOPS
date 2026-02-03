import java.util.Scanner;
abstract class Ride {
    protected double distance;

    Ride(double distance) {
        this.distance = distance;
    }

    abstract void calculateFare();
}
class BikeRide extends Ride {
    BikeRide(double distance) {
        super(distance);
    }

    void calculateFare() {
        System.out.println("Bike Ride Fare: " + (distance * 10));
    }
}
class CarRide extends Ride {
    CarRide(double distance) {
        super(distance);
    }

    void calculateFare() {
        System.out.println("Car Ride Fare: " + (distance * 15));
    }
}
class LuxuryRide extends Ride {
    LuxuryRide(double distance) {
        super(distance);
    }
    void calculateFare() {
        System.out.println("Luxury Ride Fare: " + (distance * 25));
    }
}
public class RideTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose Ride Type:");
        System.out.println("1. Bike Ride");
        System.out.println("2. Car Ride");
        System.out.println("3. Luxury Ride");
        int choice = sc.nextInt();
        System.out.print("Enter distance travelled (km): ");
        double distance = sc.nextDouble();
        Ride ride;
        if (choice == 1)
            ride = new BikeRide(distance);
        else if (choice == 2)
            ride = new CarRide(distance);
        else
            ride = new LuxuryRide(distance);
        ride.calculateFare();
    }
}

