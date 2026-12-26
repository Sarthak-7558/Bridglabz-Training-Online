package Day19Dec2026;

public class Problem3 {

    public static void main(String args[]){

        //git
        

        int stdmatrix[][]={
            {80,70,90},
            {60,80,70},
            {100,90,80}
        };



        for(int i=0; i<3; i++){
            int StudentTotal=0;
            for(int j=0; j<3; j++){
                StudentTotal=StudentTotal+stdmatrix[i][j];
            }

            System.out.println("StudentAverage:"+StudentTotal/3);

        }

        for(int j=0; j<3; j++){
            int subjectmarks=0;
            for(int i=0; i<3; i++){
                subjectmarks=subjectmarks+stdmatrix[i][j];
            }

            System.out.println("Subject Avg:"+subjectmarks/3);
        }

    }
    
}
