package DAY08;

public class MagicSquare {
    public static void main(String[] args) {
        int arr[][]={
                {8,1,6},
                {3,5,7},
                {4,9,2}
        };

        int target=arr[0][0]+arr[1][0]+arr[2][0];
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=0;j<arr.length;j++){
                sum+=arr[i][j];
            }
            if(sum != target){
                System.out.println("Not Magic ");
                return;
            }
        }
        for(int j = 0; j < arr.length; j++) {
            int sum = 0;

            for(int i = 0; i < 3; i++) {
                sum += arr[i][j];
            }

            if(sum != target) {
                System.out.println("Not Magic");
                return;
            }
        }
        int diagonal1 = 0;
        int diagonal2 = 0;

        for(int i = 0; i < arr.length; i++) {
            diagonal1 += arr[i][i];
            diagonal2 += arr[i][2-i];
        }
        if(diagonal1 != target || diagonal2 != target) {
            System.out.println("Not Magic");
            return;
        }

        System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
    }
}
