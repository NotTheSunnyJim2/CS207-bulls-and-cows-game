package org.example;

public class Player {

    private String username;
    private int numberOfBulls;
    private int numberOfCows;
    private int codesAttempted;
    private int codesDeciphered;

    public void updateBulls(int bulls){
        numberOfBulls += bulls;
    }

    public void updateCows(int cows){
        numberOfCows += cows;
    }

    public void incrementCodesAttempted() {
        codesAttempted++;
    }

    public void incrementCodesDeciphered(){
        codesDeciphered++;
    }

    public int getBulls(){
        return numberOfBulls;
    }

    public int getCows(){
        return numberOfCows;
    }

    public int getCodesAttempted(){
        return codesAttempted;
    }

    public int getCodesDeciphered(){
        return codesDeciphered;
    }
}
