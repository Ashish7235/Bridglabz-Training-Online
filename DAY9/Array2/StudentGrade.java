package Array2;


import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        // Create arrays
        int[][] marks = new int[number][3];
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Take marks input
        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Physics marks: ");
            marks[i][0] = input.nextInt();

            System.out.print("Enter Chemistry marks: ");
            marks[i][1] = input.nextInt();

            System.out.print("Enter Maths marks: ");
            marks[i][2] = input.nextInt();

            // Validate marks
            if (marks[i][0] < 0 || marks[i][1] < 0 ||
                    marks[i][2] < 0 ||
                    marks[i][0] > 100 || marks[i][1] > 100 ||
                    marks[i][2] > 100) {

                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                i--;
            }
        }

        // Calculate percentage and grade
        for (int i = 0; i < number; i++) {

            int total = marks[i][0] + marks[i][1] + marks[i][2];

            percentage[i] = (total / 300.0) * 100;

            if (percentage[i] >= 80) {
                grade[i] = "A";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
            } else {
                grade[i] = "F";
            }
        }

        // Display student results
        System.out.println("\n========== STUDENT REPORT ==========");

        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.println("Physics: " + marks[i][0]);
            System.out.println("Chemistry: " + marks[i][1]);
            System.out.println("Maths: " + marks[i][2]);

            System.out.printf("Percentage: %.2f%%%n", percentage[i]);

            System.out.println("Grade: " + grade[i]);
        }

        input.close();
    }
}
