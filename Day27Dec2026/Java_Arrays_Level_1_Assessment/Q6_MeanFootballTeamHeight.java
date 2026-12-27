package Day27Dec2026.Java_Arrays_Level_1_Assessment;

import java.util.Scanner;

public class Q6_MeanFootballTeamHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] heights = new double[11];
        double sum = 0.0;

        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();
            sum += heights[i];
        }

        double mean = sum / heights.length;
        System.out.println("Mean height of the football team: " + mean);

        input.close();
    }
}
