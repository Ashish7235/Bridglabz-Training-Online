package Array1;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the num for table ");
        int num=sc.nextInt();

        int []arr=new int[11];
        for (int i=1;i<arr.length;i++){
            arr[i]=num*i;
            System.out.println(arr[i]);
        }
    }
}
