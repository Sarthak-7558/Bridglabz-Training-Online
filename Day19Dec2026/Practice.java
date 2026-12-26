package Day19Dec2026;

import java.util.HashMap;
class Practice{

    public static void main(String args[]){
        int units[]={180,220,195,310,275,200};

        int n=units.length;
        int total=0;

        //git 

        for(int i=0; i<n; i++){
            total=total+units[i];
        }

        System.out.println("*problem 1*");

        int avg=total/n;
        System.out.println("Average is:"+avg);
        System.out.println();

        System.out.println("*problem 2*");
        System.out.println();

        int reading[]={4,-15,6,9,7,11};
        int m=reading.length;

        int spikeindex=0;
        int skippedGlitch=0;

        for(int i=0; i<m; i++){
            if(reading[i]<-10){
                skippedGlitch=reading[i];
            }
            if(reading[i]>8){
                spikeindex=i+1;
                break;
            }
        }
        System.out.println("Spike:" +spikeindex + " ,SkippedGlitch:"+skippedGlitch);

        System.out.println("*problem 3*");
        System.out.println();

        int S1[]={80,70,90};
        int S2[]={60,80,70};
        int S3[]={100,90,80};

        int Student1Total=0;
        int Student2Total=0;
        int Student3Total=0;

        int Subject1Total=S1[0]+S2[0]+S3[0];
        int Subject2Total=S1[1]+S2[1]+S3[1];
        int Subject3Total=S1[2]+S2[2]+S3[2];


        for(int i=0; i<3; i++){

            Student1Total=Student1Total+S1[i];
            Student2Total=Student2Total+S2[i];
            Student3Total=Student3Total+S3[i];
           
        }
        System.out.println("Student1avg:"+Student1Total/3);
        System.out.println("Student2avg:"+Student2Total/3);
        System.out.println("Student3avg:"+Student3Total/3);
        System.out.println("");

        System.out.println("Subject1avg:"+Subject1Total/3);
        System.out.println("Subject2avg:"+Subject2Total/3);
        System.out.println("Subject3avg:"+Subject3Total/3);

        System.out.println("*Problem 4*");
        System.out.println();

        int JerseyTags[]={3,1,3,2,1,3,4};
        int k=JerseyTags.length;

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0; i<k; i++){
            if(map.containsKey(JerseyTags[i])){
                map.put(JerseyTags[i],map.get(JerseyTags[i])+1);
            }else{
                map.put(JerseyTags[i],1);
            }
        }

        System.out.println(map);
        System.out.println();

        System.out.println("*Problem 5*");
        int Sequence[]={1,2,4,5,6};
        int N=Sequence.length+1;

        int Sum=0;
        for(int i=0; i<Sequence.length; i++){
            Sum=Sum+Sequence[i];
        }
        int SeqSum=N*(N+1)/2;

        int missing=SeqSum-Sum;
        System.out.println("Missing:"+missing);

    }


}


