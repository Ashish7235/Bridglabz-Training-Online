
import java.util.Scanner;

public class Que1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Annual Taxable Income: ");
        double sal = sc.nextDouble();

        double tax = 0;

    
        if (sal <= 300000) {
            tax = 0;
        }
        else if (sal <= 700000) {
            tax = (sal - 300000) * 0.05;
        }
        else if (sal <= 1200000) {
            tax = 20000 + (sal - 700000) * 0.10;
        }
        else {
            tax = 70000 + (sal - 1200000) * 0.15;
        }

       
        double cess = tax * 0.04;

   
        double totalTax = tax + cess;

        double netIncome = sal - totalTax;

   
        System.out.printf("Base Tax : Rs %.2f%n", tax);
        System.out.printf("Cess (4%%) : Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home : Rs %.2f%n", netIncome);

        
    }
}
