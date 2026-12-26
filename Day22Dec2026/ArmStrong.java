package Day22Dec2026;

public class ArmStrong {

    public static void main(String[] args){
        int[] arr={1531,1634,3701};

        for(int i=0; i<arr.length; i++){
            int num=arr[i];
            int sum=0;

            int temp=num;
            int countdigit=0;

            while(temp>0){
                countdigit++;
                temp=temp/10;
            }

            temp=num;

            while(temp>0){
                int digit=temp%10;
                sum=sum+(int)Math.pow(digit,countdigit);
                temp=temp/10;
            }

            if(sum==arr[i]){
                System.out.println(arr[i]+"->Special Match");
            }else{
                System.out.println(arr[i]+"->Regular Value");
            }
        }
    }
}
