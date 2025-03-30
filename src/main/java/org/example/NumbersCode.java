package org.example;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class NumbersCode extends SecretCode {

    private final String decipheredCode;

    public NumbersCode() {
        super();
        decipheredCode = generateUniqueFourDigitNumber();
    }

    private String generateUniqueFourDigitNumber() {
        Random random = new Random();
        Set<Integer> usedDigits = new HashSet<>();
        int[] digits = new int[8];

        // First digit cannot be 0 to ensure it's an 8-digit number
        digits[0] = random.nextInt(9) + 1;
        usedDigits.add(digits[0]);

        // Generate remaining 7 digits
        for (int i = 1; i < 8; i++) {
            int digit;
            do {
                digit = random.nextInt(10);
            } while (usedDigits.contains(digit));

            digits[i] = digit;
            usedDigits.add(digit);
        }

        // Convert array of digits to a string
        StringBuilder result = new StringBuilder();
        for (int digit : digits) {
            result.append(digit);
        }

        return result.toString();
    }
    public String getCode() {
        return decipheredCode;
    }
}
