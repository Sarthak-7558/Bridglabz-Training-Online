package Day22Dec2026;

public class PrimeNumber {

    public static void main(String[] args){
        int rangestart=10;
        int rangeend=30;
        int primecount=0;

        for(int i=rangestart; i<=rangeend; i++){
            int num=i;
            int cnt=0;

            for(int j=2; j<num; j++){
                if(num%j==0){
                    cnt++;
                }
            }

            if(cnt==0){
                System.out.print(num+" ");
                primecount++;
            }

        }
        System.out.println("count:-"+primecount);
    }
}
