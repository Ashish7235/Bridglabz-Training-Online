import java.util.Scanner;

public class RightCheker {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);

       int permission=sc.nextInt();

       int view=1;
       int edit=2;
       int delete=3;

        if ((permission & view) != 0) {
            System.out.println("View: Yes");
        } else {
            System.out.println("View: No");
        }

        if ((permission & edit) != 0) {
            System.out.println("Edit: Yes");
        } else {
            System.out.println("Edit: No");
        }

        if ((permission & delete) != 0) {
            System.out.println("Delete: Yes");
        } else {
            System.out.println("Delete: No");
        }
    }
}
