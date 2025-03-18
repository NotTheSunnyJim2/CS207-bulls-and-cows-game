package org.example;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class Game {

    private Player currentPlayer;
    private HashMap<String, Player> playerGameMapping;
    private String codeType;
    private Players players;
    private SecretCode secretCode;
    private boolean isGameLoaded = false;

    public Game(Player p, String codeType){
        currentPlayer = p;
        this.codeType = codeType;
    }

    public Game(Player p, String codeType, Players players){
        currentPlayer = p;
        this.codeType = codeType;
        this.players = players;
    }

    public Game(Player p){
        currentPlayer = p;
    }

    public void getHint(){
        String code = secretCode.getCode();
        StringBuilder currentHint = new StringBuilder("****");

        // Check if player has already received hints
        int hintsReceived = 0;
        for (int i = 0; i < currentHint.length(); i++) {
            if (currentHint.charAt(i) != '*') {
                hintsReceived++;
            }
        }

        // Find the next position to reveal
        if (hintsReceived < code.length()) {
            int pos;
            do {
                pos = (int) (Math.random() * code.length());
            } while (currentHint.charAt(pos) != '*');

            // Reveal the character at the selected position
            currentHint.setCharAt(pos, code.charAt(pos));

            System.out.println("Hint: Position " + (pos + 1) + " contains '" + code.charAt(pos) + "'");
        }

    }

    public void loadPlayer(String username){
        currentPlayer = players.findPlayer(username);
    }

    public void playGame(){
        this.secretCode = requestCode();
        enterGuess();

        // Save player stats after game is completed
        if (players != null) {
            players.updatePlayer(currentPlayer);
        }
    }

    public SecretCode requestCode(){
        currentPlayer.incrementCodesAttempted();
        if (codeType.equals("w")){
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
            System.out.println("Enter a guess or :a to show the answer or :h for a hint or :s to save or :q to quit: ");
            System.out.println(secretCode.getCode());// for making testing easier
            guess = scanner.nextLine();

            if (guess.equals(":a")) {
                showSolution();
                if (isGameLoaded){
                    removeSavedGame();
                }
                break;
                // should end game as a loss
            } else if (guess.equals(":h")) {
                if (numHints < secretCode.getCode().length()) {
                    getHint();
                    numHints++;
                }
                else {
                    showSolution();
                    if (isGameLoaded){
                        removeSavedGame();
                    }
                    break;
                }
                // check num of hints
            } else if (guess.equals(":s")) {
                saveGame();
                break;
            } else if (guess.equals(":q")) {
                break;
            } else if (guess.isEmpty()) {
                continue;
            } else if (guess.length() != 4) {
                System.out.println("Code is 4 chars long");
            } else if (secretCode.getCode().equals(guess)) {
                System.out.println("Correct! The code was " + guess);
                //add 1 to stats games won
                currentPlayer.incrementCodesDeciphered();
                currentPlayer.updateBulls(4); // idk if we need this
                if (isGameLoaded){
                    removeSavedGame();
                }
                break;
            } else {
                System.out.println("Wrong!");
                int bulls = calcBulls(guess);
                int cows = calcCows(guess);
                System.out.println("Number of Bulls: " + bulls + " | Number of Cows " + cows);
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
        String directory = "src/main/resources/savedGames/";
        String filename = directory + currentPlayer.getUsername() + ".sav";

        try {
            // Ensure the directory exists
            File dir = new File(directory);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Create or overwrite the save file
            File file = new File(filename);
            if (!file.exists()) {
                file.createNewFile();
            }
            else {
                // Ask player if they want to overwrite their previous game
                Scanner scanner = new Scanner(System.in);
                System.out.println("Previously saved game found.");
                System.out.println("Do you want to overwrite it? y,n (default = n)");
                String overwrite = scanner.nextLine();

                switch (overwrite){
                    case "y":
                        break;
                    default:
                        return;
                }
            }

            // Use java.io.FileWriter to write game state
            java.io.FileWriter writer = new java.io.FileWriter(file);

            // Write game state information
            writer.write("Player:" + currentPlayer.getUsername() + "\n");
            writer.write("CodeType:" + codeType + "\n");
            writer.write("SecretCode:" + secretCode.getCode() + "\n");
            writer.write("Bulls:" + currentPlayer.getBulls() + "\n");
            writer.write("Cows:" + currentPlayer.getCows() + "\n");
            writer.write("CodesAttempted:" + currentPlayer.getCodesAttempted() + "\n");
            writer.write("CodesDeciphered:" + currentPlayer.getCodesDeciphered() + "\n");

            writer.close();
            System.out.println("Game saved successfully for " + currentPlayer.getUsername());
        } catch (IOException e) {
            System.out.println("Error saving game: " + e.getMessage());
        }
    }

    public void loadGame(){
        String directory = "src/main/resources/savedGames/";
        String filename = directory + currentPlayer.getUsername() + ".sav";

        try {
            File file = new File(filename);
            if (!file.exists()) {
                System.out.println("No saved game found for " + currentPlayer.getUsername());
                return;
            }
            this.isGameLoaded = true;
            Scanner fileScanner = new Scanner(file);
            String line;
            String secretCodeValue = null;

            while (fileScanner.hasNextLine()) {
                line = fileScanner.nextLine();
                String[] parts = line.split(":", 2);

                if (parts.length < 2) continue;

                switch (parts[0]) {
                    case "Player":
                        // Player should already be set when this method is called
                        break;
                    case "CodeType":
                        this.codeType = parts[1];
                        break;
                    case "SecretCode":
                        secretCodeValue = parts[1];
                        break;
                    case "Bulls":
                        currentPlayer.updateBulls(Integer.parseInt(parts[1]));
                        break;
                    case "Cows":
                        currentPlayer.updateCows(Integer.parseInt(parts[1]));
                        break;
                    case "CodesAttempted":
                        currentPlayer.setCodesAttempted(Integer.parseInt(parts[1]));
                        break;
                    case "CodesDeciphered":
                        currentPlayer.setCodesDeciphered(Integer.parseInt(parts[1]));
                        break;
                }
            }
            fileScanner.close();

            // Create the appropriate SecretCode object based on codeType
            if (codeType.equals("w")) {
                this.secretCode = new LettersCode("src/main/resources/words");
                // Set the code to the saved value
                ((LettersCode)secretCode).setCode(secretCodeValue);
            } else {
                this.secretCode = new NumbersCode();
                // Set the code to the saved value
                ((NumbersCode)secretCode).setCode(secretCodeValue);
            }

            System.out.println("Game loaded successfully for " + currentPlayer.getUsername());
            // Continue the game with the loaded state
            enterGuess();
        } catch (IOException e) {
            System.out.println("Error loading game: " + e.getMessage());
        }
    }

    public void removeSavedGame(){
        String directory = "src/main/resources/savedGames/";
        String filename = directory + currentPlayer.getUsername() + ".sav";
        File targetFile = new File(filename);
        targetFile.delete();
    }

    public void showSolution(){
        System.out.println("The secret code was: " + secretCode.getCode());
    }

}
