package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class LettersCode extends SecretCode{
    private final ArrayList<String> codes = new ArrayList<String>();
    private int ranNum;

    public LettersCode(String filename){
        super();
        try {
            File file = new File(filename);
            Scanner myReader = new Scanner(file);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                codes.add(data);
            }
            myReader.close();
            ranNum = (int) (Math.random() * codes.size());
            decipheredCode = codes.get(ranNum);
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

}


