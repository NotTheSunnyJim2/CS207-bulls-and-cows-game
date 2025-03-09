package org.example;

import java.util.Scanner;

public class Main {
    // Main func game runs here///////////////////////////////////////////////////////////////
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Bulls and Cows:");
        System.out.println("To start playing login with username");
        String username = scanner.nextLine();

        Game game = new Game(new Player("Player0"));


    }
}
