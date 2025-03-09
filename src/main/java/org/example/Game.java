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

    public Player loadPlayer(String username){
        return null;
    }

    public void playGame(){
        this.secretCode = requestCode();
        int numBulls = 0;
        int numCows = 0;
        enterGuess();

    }

    public SecretCode requestCode(){
        if (codeType.equals("letter")){
            return new LettersCode();
        }
        else {
            return new NumbersCode();
        }
    }

    public void enterGuess(){
        String guess = "";
        int numHints = 0;
        currentPlayer.incrementCodesAttempted();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Enter a guess or :s to show solution or :h for a hint or :q to quit: ");
            guess = scanner.nextLine();

            if (secretCode.getCode().equals(guess)) {
                System.out.println("Correct! The code was " + guess);
                //add 1 to stats games won
                currentPlayer.incrementCodesDeciphered();
                break;
            } else if (guess.equals(":s")) {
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
            } else {
                System.out.println("Wrong!");
            }
        }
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
    public static void main(String[] args){
        System.out.println("This is the driver class");
    }
}
