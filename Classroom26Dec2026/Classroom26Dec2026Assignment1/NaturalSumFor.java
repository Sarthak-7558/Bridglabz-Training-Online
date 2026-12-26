package Classroom26Dec2026.Classroom26Dec2026Assignment1;

import java.util.Scanner;

public class NaturalSumFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n > 0) {
            int sum = 0;

            for (int i = 1; i <= n; i++) {
                sum = sum + i;
            }

            int formula = n * (n + 1) / 2;
            System.out.println("Sum using for loop: " + sum);
            System.out.println("Sum using formula: " + formula);
            System.out.println("Both results are equal: " + (sum == formula));
        } else {
            System.out.println("Not a natural number");
        }
    }
}
