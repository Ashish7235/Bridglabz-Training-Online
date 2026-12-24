
import java.util.Arrays;
public class ShiftZeros {
    public static void main(String[] args) {

        int[] arr = {0, 14, 0, 28, 9, 0, 35};

        int ind = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[ind] = arr[i];
                ind++;
            }
        }

        while (ind < arr.length) {
            arr[ind] = 0;
            ind++;
        }

        System.out.println(Arrays.toString(arr));
    }
}
