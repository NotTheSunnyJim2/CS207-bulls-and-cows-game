package org.example;

import java.util.HashMap;
import java.util.Scanner;

public class Game {

    private Player currentPlayer;
    private HashMap<String, Player> playerGameMapping;
    private String codeType;
    private Players players;
    private SecretCode secretCode;

    public Game(Player p, String codeType){
        currentPlayer = p;
        this.codeType = codeType;
    }

    public Game(Player p){
        currentPlayer = p;
    }

    public String getHint(){
        //TODO
        return null;
    }

    public void loadPlayer(String username){
        currentPlayer = players.findPlayer(username);
    }

    public void playGame(){
        this.secretCode = requestCode();
        int numBulls = 0;
        int numCows = 0;
        enterGuess();

    }

    public SecretCode requestCode(){
        currentPlayer.incrementCodesAttempted();
        if (codeType.equals("letter")){
            return new LettersCode("src/main/resources/words");
        }
        else {
            return new NumbersCode();
        }
    }

    public void enterGuess(){
        String guess = "";
        int numHints = 0;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Enter a guess or :s to show solution or :h for a hint or :q to quit: ");
            guess = scanner.nextLine();

            if (guess.equals(":s")) {
                showSolution();
                break;
                // should end game as a loss
            } else if (guess.equals(":h")) {
                if (numHints < secretCode.getCode().length()) {
                    getHint();
                    numHints++;
                }
                else {
                    showSolution();
                    break;
                }
                // check num of hints
            } else if (guess.equals(":q")) {
                break;
            } else if (guess.isEmpty()) {
                System.out.println("Enter a guess or :s to show solution or :h for a hint: ");

            } else if (guess.length() != 4) {
                System.out.println("Code is 4 chars long");
            } else if (secretCode.getCode().equals(guess)) {
                System.out.println("Correct! The code was " + guess);
                //add 1 to stats games won
                currentPlayer.incrementCodesDeciphered();
                currentPlayer.updateBulls(4); // idk if we need this
                break;
            } else {
                System.out.println("Wrong!");
                int bulls = calcBulls(guess);
                int cows = calcCows(guess);
                System.out.println("Number of Bulls: " + bulls + " | Number of Cows" + cows);
                currentPlayer.updateBulls(bulls);
                currentPlayer.updateCows(cows);
            }
        }
    }

    private int calcBulls(String guess){
        char[] guessArr = guess.toCharArray();
        char[] codeArr = secretCode.getCode().toCharArray();
        int bulls = 0;

        for (int i = 0; i < 4; i++) {
            if (guessArr[i] == codeArr[i]){
                bulls++;
            }
        }
        return bulls;
    }

    private int calcCows(String guess){
        char[] guessArr = guess.toCharArray();
        char[] codeArr = secretCode.getCode().toCharArray();
        int cows = 0;
        for (int i = 0; i < 4; i++) { // probably a better way of doing this
            for (int j = 0; j < 4; j++) {
               if (guessArr[i] == codeArr[j] && i != j){
                   cows++;
               }
            }
        }
        return cows;
    }

    public void saveGame(){
        //TODO
    }

    public void loadGame(){
        //TODO
    }

    public SecretCode showSolution(){
        //TODO
        return null;
    }


}
