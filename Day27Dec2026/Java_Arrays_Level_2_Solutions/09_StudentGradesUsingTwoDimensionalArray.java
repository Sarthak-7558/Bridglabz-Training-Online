package Day27Dec2026.Java_Arrays_Level_2_Solutions;

import java.util.Scanner;

public class StudentGradesUsingTwoDimensionalArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of students.");
            input.close();
            return;
        }

        int[][] marks = new int[number][3];
        double[] percentage = new double[number];
        String[] grade = new String[number];

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Enter marks for student " + (i + 1));

            for (int j = 0; j < marks[i].length; j++) {
                String subject = j == 0 ? "Physics" : j == 1 ? "Chemistry" : "Maths";
                System.out.print(subject + ": ");
                marks[i][j] = input.nextInt();
            }

            if (marks[i][0] < 0 || marks[i][0] > 100
                    || marks[i][1] < 0 || marks[i][1] > 100
                    || marks[i][2] < 0 || marks[i][2] > 100) {
                System.out.println("Invalid marks. Enter the marks again.");
                i--;
            }
        }

        for (int i = 0; i < marks.length; i++) {
            int total = 0;

            for (int j = 0; j < marks[i].length; j++) {
                total += marks[i][j];
            }

            percentage[i] = total / 3.0;

            if (percentage[i] >= 80) {
                grade[i] = "A";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
            } else {
                grade[i] = "R";
            }
        }

        System.out.println("Physics\tChemistry\tMaths\tPercentage\tGrade");
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("%d\t%d\t\t%d\t%.2f%%\t\t%s%n",
                    marks[i][0], marks[i][1], marks[i][2],
                    percentage[i], grade[i]);
        }

        input.close();
    }
}
