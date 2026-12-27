package Day27Dec2026.Java_Arrays_Level_2_Solutions;

import java.util.Scanner;

public class ReverseNumberUsingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a non-negative number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        int temp = number;
        int count = 0;

        do {
            count++;
            temp /= 10;
        } while (temp != 0);

        int[] digits = new int[count];
        int[] reversedDigits = new int[count];

        for (int i = 0; i < digits.length; i++) {
            digits[i] = number % 10;
            number /= 10;
        }

        for (int i = 0; i < digits.length; i++) {
            reversedDigits[i] = digits[digits.length - 1 - i];
        }

        System.out.print("Reversed number: ");
        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }
        System.out.println();

        input.close();
    }
}
