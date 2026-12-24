import java.util.Scanner;

public class Discriminant {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in)  ;

      int a=sc.nextInt();
      int b=sc.nextInt();
      int c=sc.nextInt();

      int D=b*b-(4*a*c);

      if(D==0){
          System.out.println("One repeted root exist");
          double root = -b / (2 * a);
      }
      else if(D<0){
          System.out.println("No root Exist");
        }

      else{
          System.out.println("Two Distinct root Exist");
          double root1 = (-b + Math.sqrt(D)) / (2 * a);
          double root2 = (-b - Math.sqrt(D)) / (2 * a);

          System.out.printf("Root 1: %.2f | Root 2: %.2f%n",root1, root2);
          System.out.println("Discriminant : "+D);

      }
    }
}
