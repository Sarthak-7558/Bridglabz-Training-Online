package Day27Dec2026.Java_Arrays_Level_2_Solutions;

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int employeeCount = 10;
        double[] salary = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] bonus = new double[employeeCount];
        double[] newSalary = new double[employeeCount];
        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        for (int i = 0; i < employeeCount; i++) {
            System.out.println("Employee " + (i + 1));

            System.out.print("Enter salary: ");
            double enteredSalary = input.nextDouble();

            System.out.print("Enter years of service: ");
            double enteredYears = input.nextDouble();

            if (enteredSalary <= 0 || enteredYears < 0) {
                System.out.println("Invalid input. Enter the details again.");
                i--;
                continue;
            }

            salary[i] = enteredSalary;
            yearsOfService[i] = enteredYears;
        }

        for (int i = 0; i < employeeCount; i++) {
            double bonusRate = yearsOfService[i] > 5 ? 0.05 : 0.02;
            bonus[i] = salary[i] * bonusRate;
            newSalary[i] = salary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.println("Total bonus payout: " + totalBonus);
        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);

        input.close();
    }
}
