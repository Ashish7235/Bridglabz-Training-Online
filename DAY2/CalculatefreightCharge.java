
import java.util.Scanner;

public class CalculatefreightCharge {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone: ");
        char zone = sc.next().charAt(0);

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Is Cargo Hazardous? (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is Priority Overnight? (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;
        double baseCharge = 0;
        double heavyFee = 0;
        double hazardFee = 0;
        double totalCharge = 0;

        switch(zone) {
            case 'N': 
            rate = 12;
             break;
            case 'S': 
            rate = 15; 
            break;
            case 'E': 
            rate = 18; 
            break;
            case 'W':
            rate = 14; 
            break;
            default:
                System.out.println("Invalid Zone");
                
        }

        baseCharge = weight * rate;

        if(weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if(hazardous) {
            hazardFee = 500;
        }

        totalCharge = baseCharge + heavyFee + hazardFee;

        if(priority) {
            totalCharge = totalCharge * 1.25;
        }

        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total : Rs %.2f%n", totalCharge);

        sc.close();
    }
}
