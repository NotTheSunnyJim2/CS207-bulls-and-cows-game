package org.example;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class NumbersCode extends SecretCode {

    private String decipheredCode;

    public NumbersCode() {
        super();
        decipheredCode = generateUniqueFourDigitNumber();
    }

    private String generateUniqueFourDigitNumber() {
        Random random = new Random();
        Set<Character> digits = new HashSet<>();
        StringBuilder code = new StringBuilder();

        while (code.length() < 4) {
            char digit = (char) (random.nextInt(10) + '0'); // Generate a random digit (0-9)
            if (digits.add(digit)) { // Add to the set if it's unique
                code.append(digit);
            }
        }

        return code.toString();
    }

}
