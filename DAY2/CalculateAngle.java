import java.util.Scanner;
public class CalculateAngle {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the hour: ");
        int hour = sc.nextInt();
        System.out.print("Enter the minute: ");
        int minute = sc.nextInt();


        double hourangle = (hour %12)*30 + minute*0.5;
        double minuteAngle = minute * 6;
        double angle = Math.abs(hourangle - minuteAngle);
   
        

        if(angle>180){
            angle=360-angle;
        }
        System.out.println("The smallest angle is: " + angle);

    }
}
