public class Que3 {
    
    public static void main(String[] args) {
        int[][] marks={
            {80,70,90},
            {60,80,70},
            {100,90,80}
        };
            for(int i=0;i<marks.length;i++){
                int sum=0;
                for(int j=0;j<marks[i].length;j++){
                    sum+=marks[i][j];
                }
                double average=(double)sum/marks[i].length;
                System.out.println("Average marks of student "+(i+1)+": "+average);
            }
            for(int i=0;i<marks[0].length;i++){
                int sum=0;
                for(int j=0;j<marks.length;j++){
                    sum+=marks[j][i];
                }
                double average=(double)sum/marks.length;
                System.out.println("Average marks of subject "+(i+1)+": "+average);
            }
    }
}


