package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Bulls and Cows:");
        System.out.println("To start playing login with username");
       // String username = scanner.nextLine();
        //TODO do create new player and existing player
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

                    Game game = new Game(new Player("Player0"), codeType);
                    game.playGame();
                    break;
                case "2":
                    // TODO load game
                    break;
                case "3":
                    //TODO view stats
                    break;
                case "4":
                    //TODO view stats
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
