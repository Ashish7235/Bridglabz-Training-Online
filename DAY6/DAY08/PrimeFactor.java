package DAY08;

import java.util.ArrayList;
import java.util.Scanner;

public class PrimeFactor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num=sc.nextInt();

        int original=num;
        ArrayList<Integer> al=new ArrayList<>();

        for (int d = 2; d <= num / d; d++) {   //num=d*d

            while (num % d == 0) {
                al.add(d);
                num= num / d;
            }
        }



        if (num> 1) {
            al.add(num);
        }
        System.out.println("Prime Factors of " + original + ": " + al);
    }
}
