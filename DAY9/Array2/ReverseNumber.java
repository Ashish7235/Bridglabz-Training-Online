package Array2;


import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Find the count of digits
        int temp = number;
        int count = 0;

        while (temp != 0) {
            count++;
            temp = temp / 10;
        }

        // Create arrays
        int[] digits = new int[count];
        int[] reverse = new int[count];

        // Store digits in array
        for (int i = 0; i < count; i++) {

            digits[i] = number % 10;
            number = number / 10;
        }

        // Store digits in reverse order
        for (int i = 0; i < count; i++) {

            reverse[i] = digits[count - 1 - i];
        }

        // Display reversed number
        System.out.print("Reversed number: ");

        for (int i = 0; i < count; i++) {
            System.out.print(digits[i]);
        }

        input.close();
    }
}
