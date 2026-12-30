/*
 * Program Title:   ABA Checksum Checker
 * Programmer:      Neda Monshedi
 * Compiled Date:   10/16/2025
 * Due Date:        11/28/2025
 *
 * Description: Checks whether a nine-digit ABA routing number is valid
 *              according to the ABA checksum rule (weights 3, 7, 1 repeated).
 *
 * Input:  A nine-digit number (or -9999 to quit)
 * Output: Calculated checksum and validity status
 */
package abachecksumchecker;

import java.util.Scanner;

public class ABAChecksumChecker {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("Enter 9 digits or -9999 to quit >> ");
                String userInput = input.nextLine().trim();

                if (userInput.equals("-9999")) {
                    System.out.println("Program ended.");
                    break;
                }

                if (userInput.length() != 9) {
                    System.out.println("Error: You must enter exactly 9 digits.");
                    continue;
                }

                int[] digits = convertToDigits(userInput);
                if (digits == null) {
                    System.out.println("Error: You must enter digits.");
                    continue;
                }

                int checksum = calculateChecksum(digits);
                System.out.println("Checksum: " + checksum);

                if (isValid(checksum)) {
                    System.out.println("The checksum is valid.");
                } else {
                    System.out.println("The checksum is invalid.");
                }
            }
        }
    }

    public static int[] convertToDigits(String input) {
        int[] digits = new int[9];
        for (int i = 0; i < 9; i++) {
            char ch = input.charAt(i);
            if (!Character.isDigit(ch)) {
                return null;
            }
            digits[i] = ch - '0';
        }
        return digits;
    }

    public static int calculateChecksum(int[] d) {
        return 3 * d[0] + 7 * d[1] + d[2]
             + 3 * d[3] + 7 * d[4] + d[5]
             + 3 * d[6] + 7 * d[7] + d[8];
    }

    public static boolean isValid(int checksum) {
        return checksum % 10 == 0;
    }
}
