package Day22Dec2026;

public class DiagonalPrinting {

    public static void main(String[] args){

       int[][] matrix= {
               {10,20,30},
               {40,50,60},
               {70,80,90}
       };

       int n= matrix.length;
       int PrimaryDiagonalSum=0;
       int SecondaryDiagonalSum=0;

       System.out.println("First Diagonal:-");
       for(int i=0; i<n; i++){
           System.out.print(matrix[i][i]+" ");
           PrimaryDiagonalSum=PrimaryDiagonalSum+matrix[i][i];
       }

       System.out.println();

       System.out.println("Second Diagonal:-");
       for(int i=0; i<n; i++){
           System.out.print(matrix[i][n-i-1]+" "); //git
           SecondaryDiagonalSum=SecondaryDiagonalSum+matrix[i][n-i-1];
       }

       System.out.println();

       System.out.println("Primary Diagonal Sum:-"+PrimaryDiagonalSum);
       System.out.println("Secondary Diagonal Sum:-"+SecondaryDiagonalSum);
    }
}
