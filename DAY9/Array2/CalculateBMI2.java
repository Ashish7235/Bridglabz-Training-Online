package Array2;

import java.util.Scanner;

public class CalculateBMI2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        // Create 2D array and status array
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        // Take input for weight and height
        for (int i = 0; i < number; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");
            personData[i][0] = input.nextDouble();

            System.out.print("Enter height in meters: ");
            personData[i][1] = input.nextDouble();

            // Validate input
            if (personData[i][0] <= 0 ||
                    personData[i][1] <= 0) {

                System.out.println("Invalid input! Enter positive values.");
                i--;
            }
        }

        // Calculate BMI and weight status
        for (int i = 0; i < number; i++) {

            personData[i][2] = personData[i][0] /
                    (personData[i][1] * personData[i][1]);

            if (personData[i][2] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] < 25) {
                weightStatus[i] = "Normal Weight";
            } else if (personData[i][2] < 40) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display results
        System.out.println("\n========== BMI REPORT ==========");

        for (int i = 0; i < number; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.println("Weight: " +
                    personData[i][0] + " kg");

            System.out.println("Height: " +
                    personData[i][1] + " m");

            System.out.printf("BMI: %.2f%n",
                    personData[i][2]);

            System.out.println("Status: " +
                    weightStatus[i]);
        }

        input.close();
    }
}
