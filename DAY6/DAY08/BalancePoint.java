package DAY08;

public class BalancePoint {
    public static void main(String[] args) {
        int[] weights = {1, 7, 3, 6, 5, 6};

        int totalSum = 0;

        for (int i = 0; i < weights.length; i++) {
            totalSum += weights[i];
        }

        int leftSum=0;
        boolean found=false;

        for(int i=0;i<weights.length;i++){
            int rightSum=totalSum-leftSum-  weights[i];
            if(leftSum==rightSum){
                System.out.println("Equilibrium point " + (i+1) + " weigth is "+ weights[i]);
                found=true;
                break;
            }
            leftSum+=weights[i];

        }
        if(!found) System.out.println("No Balance Point ");
    }
}
