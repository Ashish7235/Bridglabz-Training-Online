package DAY08;

public class BankDeposite {
    public static void main(String[] args) {
        int []deposite={500,0,1200,99999,300};
        int sum=0;
        for(int i=0;i<deposite.length;i++){
                if(deposite[i]==0){
                    System.out.println("Skipped canceled slip");
                    continue;

                }
                if(deposite[i]==99999){
                    System.out.println("Emergency freeze triggered!");
                    break;
                }
             sum+=deposite[i];
        }
        System.out.println("Audited Valid Total: " +sum);
    }
}
