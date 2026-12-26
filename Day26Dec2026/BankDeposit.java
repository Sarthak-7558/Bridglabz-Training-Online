package Day26Dec2026;

public class BankDeposit {

    public static void main(String[] args){

        int[] Deposit= {500, 0, 1200, 99999, 300};

        int result=0;

        for(int i=0; i<Deposit.length; i++){
            if(Deposit[i]==99999){
                System.out.println("Emergency freeze triggered!");
            }
            else if(Deposit[i]==0){
                System.out.println("Skipped canceled slip");
            }else{
                result=result+Deposit[i];
            }
        }
        System.out.println("Audited Total:"+result);
    }
}
