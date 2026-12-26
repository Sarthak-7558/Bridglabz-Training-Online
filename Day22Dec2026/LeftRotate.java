package Day22Dec2026;

import java.util.ArrayList;
import java.util.*;
public class LeftRotate {

    public static void main(String[] args){
        ArrayList<Integer> list =new ArrayList<>(Arrays.asList(10,20,30,40,50));
        int k=2;
        int n=list.size();

        Collections.reverse(list.subList(0,k));
        Collections.reverse(list.subList(k,n));
        Collections.reverse(list);

        System.out.print(list);
    }
}
