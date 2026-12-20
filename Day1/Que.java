public class Que {
    public static void main(String[] args) {
        int[] readings = {4, -15, 6, 9, 7, 11};
        boolean spFound = false;

        for (int i = 0; i <readings.length; i++) {
         
            if (readings[i] < -10) {
                System.out.println("Skip : " + readings[i] + " C");
                continue;
            }
            if (readings[i] > 8) {
                System.out.println("Danger" 
                        + (i + 1) + " (" + readings[i] + " C)");

                spFound = true;
                break;
            }
        }

        if (!spFound) {
            System.out.println("All Safe");
        }
    }
}