
public class PrimeNumber {
    public static void main(String[] args) {

        int count = 0;

        System.out.print("Primes (10-30): [");

        for (int num = 10; num <= 30; num++) {
            int flag = 0;

            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    flag = 1;
                    break;
                }
            }

            if (flag == 0) {
                if (count > 0) {
                    System.out.print(", ");
                }
                System.out.print(num);
                count++;
            }
        }

        System.out.println("] | Count: " + count);
    }
}

