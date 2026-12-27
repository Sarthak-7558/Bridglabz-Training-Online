package Day27Dec2026.Java_Arrays_Level_2_Solutions;

import java.util.Scanner;

public class LargestAndSecondLargestDigitDynamicArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int maxDigit = 10;

        System.out.print("Enter a non-negative number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        int[] digits = new int[maxDigit];
        int index = 0;

        while (number != 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];

                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                digits = temp;
            }

            digits[index] = number % 10;
            number /= 10;
            index++;
        }

        if (index < 2) {
            System.out.println("At least two digits are required.");
            input.close();
            return;
        }

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] < largest) {
                secondLargest = digits[i];
            }
        }

        if (secondLargest == -1) {
            System.out.println("A distinct second-largest digit does not exist.");
        } else {
            System.out.println("Largest digit: " + largest);
            System.out.println("Second largest digit: " + secondLargest);
        }

        input.close();
    }
}
