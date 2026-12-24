
import java.util.Scanner;

public class HotelRoom {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter room type (S/D/U):");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.println("Is peak season? (true/false)");
        boolean isPeakSeason = sc.nextBoolean();

        System.out.println("Enter no of nights:");
        int nights = sc.nextInt();

        System.out.println("Is there weekend? (true/false)");
        boolean isWeekend = sc.nextBoolean();

        System.out.println("Breakfast required? ");
        boolean isBreakfast = sc.nextBoolean();

        double baseRate = 0;
        switch (room) {

            case 'S':
                baseRate = 2500;
                break;

            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid room type");
                return;
        }
        if (isPeakSeason) {
            baseRate = baseRate + (baseRate * 0.25);
        }

        if (isWeekend) {
            baseRate = baseRate + 500;
        }

        if (isBreakfast) {
            baseRate = baseRate + 350;
        }

        double total = baseRate * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n", baseRate);
        System.out.printf("Total Bill: Rs %.2f%n", total);


    }
}
