package org.example;

import java.util.Random;

public class NumbersCode extends SecretCode {

    public NumbersCode(){
        super();
        Random random = new Random();
        decipheredCode = String.valueOf(random.nextInt(9000)+1000);
    }
}
