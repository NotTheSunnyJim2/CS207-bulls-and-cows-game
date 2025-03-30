package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Players players = new Players();
        System.out.println("Welcome to Bulls and Cows:");
        System.out.println("To start playing login with username. If username not in the database then new account will be made");
        String username = scanner.nextLine();
        Player player = players.findPlayer(username);

        if (player == null){
            player = new Player(username);
            players.addPlayer(player);
            System.out.println("No existing player found");
            System.out.println("Creating new player " + username);
        }
        else {
            System.out.println("Welcome back " + player.getUsername());
        }

        int exit = 1;
        while (exit == 1) {
            System.out.println("What do you want to do: Select number");
            System.out.println("1: new game | 2: load game | 3: view stats | 4: leaderboard | 5: quit");
            String command = scanner.nextLine();
            switch (command) {
                case "1":
                    System.out.println("Guess word(w) or number(n): Default = word");
                    String codeType = scanner.nextLine();
                    if (!codeType.equals("w") && !codeType.equals("n")){
                        codeType = "w";
                    }

                    Game game = new Game(player, codeType, players);
                    game.playGame();
                    break;
                case "2":
                    System.out.println("Loading saved game...");
                    String loadCodeType = "w"; // actually doesnt matter
                    Game loadedGame = new Game(player, loadCodeType);
                    loadedGame.loadGame();
                    break;
                case "3":
                    System.out.println(player.getUsername() + " Stats:");
                    System.out.println("Codes Deciphered: " + player.getCodesDeciphered());
                    System.out.println("Codes Attempted: " + player.getCodesAttempted());
                    System.out.println("Number of Bulls: " + player.getBulls());
                    System.out.println("Number of Cows: " + player.getCows());
                    break;
                case "4":
                    System.out.println("Top 10 Leaderboard:");
                    players.showLeaderboard();
                    break;
                case "5":
                    exit = 0;
                    break;
                default:
                    System.out.println("Invalid choice");

            }
        }
    }
}
