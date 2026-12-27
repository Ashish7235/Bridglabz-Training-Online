package Array1;

import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] arr = new double[10];
        double total = 0.0;
        int ind = 0;

        while (true){
            System.out.println("Enter the Number : ");
            double num=sc.nextDouble();

            if(num<=0) break;
            if(ind==10) break;
            arr[ind]=num;
            System.out.println("numbers enterwed");
            for (int i = 0; i < ind; i++) {
                System.out.println(arr[i]);
                total+=arr[i];
                System.out.println("Sum of all numbers: " + total);

            }
        }
    }
}
