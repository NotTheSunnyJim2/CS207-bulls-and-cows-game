package org.example;

public class Player {

    private String username;
    private int numberOfBulls;
    private int numberOfCows;
    private int codesAttempted;
    private int codesDeciphered;

    public Player(String username){
        this.username = username;
        this.numberOfBulls = 0;
        this.numberOfCows = 0;
        this.codesAttempted = 0;
        this.codesDeciphered = 0;
    }

    public void updateBulls(int bulls){
        this.numberOfBulls = bulls;
    }

    public void updateCows(int cows){
        this.numberOfCows = cows;
    }

    public void incrementCodesAttempted() {
        this.codesAttempted++;
    }

    public void incrementCodesDeciphered(){
        this.codesDeciphered++;
    }

    public String getUsername(){
        return username;
    }

    public int getBulls(){
        return this.numberOfBulls;
    }

    public int getCows(){
        return this.numberOfCows;
    }

    public int getCodesAttempted(){
        return this.codesAttempted;
    }

    public int getCodesDeciphered(){
        return this.codesDeciphered;
    }
}
