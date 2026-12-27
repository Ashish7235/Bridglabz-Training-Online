package Array1;

import java.util.Scanner;

public class UserVote {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int []arr=new int[10];
        System.out.println("Enter theage of students : ");
        for (int i =0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        for (int i=0;i<arr.length;i++){
            if (arr[i] < 0) {
                System.out.println("Invalid age: " + arr[i]);
            }
            if(arr[i]<18){
                System.out.println("The student with the age " +arr[i] + " cannot vote.");

            }else{
                System.out.println("The student with the age " +arr[i]+ " can vote.");
            }
        }

    }
}
