
package org.example;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class LettersCode extends SecretCode {

    public static ArrayList<String> code = new ArrayList<String>();
    public static String savedCode;
    public static int ranNum = (int) (Math.random() * 15);


    public static void main(String[] args) {
        try {
            File myObj = new File("WordFile.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                code.add(data);
            }
            myReader.close();
            LettersCodeArray();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }


    public static void LettersCodeArray(){

        savedCode = code.get(ranNum);
        System.out.println(savedCode);
    }

    public LettersCode() {


    }

}