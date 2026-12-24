import java.util.Scanner;
public class SmartThermostat {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Season : ");
        char Season=sc.next().toUpperCase().charAt(0);

        System.out.println("Enter Temperature : ");
        int temp=sc.nextInt();

        String mode ;

        if (Season == 'S') {

            if (temp > 28) {
                mode = "High Cool";
            }
            else if (temp >= 23) {
                mode = "Eco Cool";
            }
            else {
                mode = "Fan Only";
            }

            System.out.println("Season: Summer");

        }
        else if (Season == 'W') {

            if (temp < 16) {
                mode = "High Heat";
            }
            else if (temp <= 22) {
                mode = "Eco Heat";
            }
            else {
                mode = "Fan Only";
            }

            System.out.println("Season: Winter");

        }
        else {
            System.out.println("Invalid Season");
            return;
        }
        System.out.println("Temp : "+temp);
        System.out.println("Mode : "+mode);
    }
}
