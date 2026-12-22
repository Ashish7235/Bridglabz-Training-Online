import java.util.Scanner;

public class BakeryReceipt {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bread loaves: ");
        int loaves = sc.nextInt();

        System.out.print("Enter number of butter buns: ");
        int buns = sc.nextInt();

        double breadPrice = 40.00;
        double bunPrice = 15.00;
        double carryBagFee = 5.00;

        double breadTotal = loaves * breadPrice;
        double bunTotal = buns * bunPrice;

        double totalPayable = breadTotal + bunTotal + carryBagFee;

        System.out.printf("Bread Loaves (%d x Rs %.2f): Rs %.2f%n", loaves, breadPrice, breadTotal);
        System.out.printf("Butter Buns (%d x Rs %.2f): Rs %.2f%n", buns, bunPrice, bunTotal);
        System.out.printf("Carry Bag Fee: Rs %.2f%n", carryBagFee);
        System.out.printf("Total Payable: Rs %.2f%n", totalPayable);

        
    }
}