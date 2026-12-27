package Array2;

import java.util.Scanner;

public class Frequency {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Step 1: Find the count of digits
        int temp = number;
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                count++;
                temp = temp / 10;
            }
        }

        // Step 2: Store digits in an array
        int[] digits = new int[count];

        temp = Math.abs(number);

        for (int i = 0; i < count; i++) {
            digits[i] = temp % 10;
            temp = temp / 10;
        }

        // Step 3: Create frequency array
        int[] frequency = new int[10];

        // Step 4: Count frequency of each digit
        for (int i = 0; i < count; i++) {
            int digit = digits[i];
            frequency[digit]++;
        }

        // Step 5: Display frequency
        System.out.println("Digit frequencies:");

        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + " = " + frequency[i]);
            }
        }

        input.close();
    }
}
