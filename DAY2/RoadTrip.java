import java.util.Scanner;

public class RoadTrip {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total distance (km): ");
        double distance = sc.nextDouble();

        System.out.print("Enter car mileage (km/L): ");
        double mileage = sc.nextDouble();

        System.out.print("Enter petrol price (Rs/L): ");
        double petrolPrice = sc.nextDouble();

        System.out.print("Enter number of friends: ");
        int friends = sc.nextInt();

        double fuelNeeded = distance / mileage;
        double totalFuelCost = fuelNeeded * petrolPrice;
        double sharePerHead = totalFuelCost / friends;

        System.out.printf("Fuel Needed : %.2f L%n", fuelNeeded);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalFuelCost);
        System.out.printf("Share Per Head : Rs %.2f%n", sharePerHead);

        sc.close();
    }
}