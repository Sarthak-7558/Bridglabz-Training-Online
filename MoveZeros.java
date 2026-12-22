import static java.util.Collections.swap;

public class MoveZeros {

    public static void main(String[] args){
        int[] arr={0,18,14,0,28,9,0,35};
        int n= arr.length;
        int i=0;

       for(int j=0; j<n; j++){
           if(arr[j]!=0){
               int temp=arr[i];
               arr[i]=arr[j];
               arr[j]=temp;

               i++;
           }
       }

       for(int k=0; k<n; k++){
           System.out.print(arr[k]+" ");
       }


    }
}
