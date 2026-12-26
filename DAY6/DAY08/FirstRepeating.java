package DAY08;

public class FirstRepeating {
    public static void main(String[] args) {
        int [] codes={4,7,2,7,9,2,5};


        boolean found=false;
        for (int i=0;i<codes.length;i++){
            for(int j=0;j<i;j++){
                if(codes[i]==codes[j]){
                    System.out.println("First repeating found : " +codes[i]+ "at position" +(i+1));
                    found=true;
                    break;

                }
            }
            if(found) break;
        }
        if(!found) System.out.println("no repeating element");
    }
}
