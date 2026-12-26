package Day26Dec2026;

import java.util.*;
public class FactorizationPrime {

    public static void main(String[] args){
        int n=360;
        ArrayList<Integer> arr=new ArrayList<>();

        for(int i=2; i*i<=n; i++){
            while(n%i==0){
                arr.add(i);
                n=n/i;
            }
        }
        if(n>1){
            arr.add(n);
        }
        System.out.println("Prime Factors:"+arr);
    }
}
