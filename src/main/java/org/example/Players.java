package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Players {

    private ArrayList<Player> allPlayers;
    private final String PLAYERS_FILE = "src/main/resources/players.dat";

    public Players(){
        allPlayers = new ArrayList<>();
        loadPlayers();
    }

    private void loadPlayers() {
        File file = new File(PLAYERS_FILE);
        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String username = parts[0];
                    int bulls = Integer.parseInt(parts[1]);
                    int cows = Integer.parseInt(parts[2]);
                    int codesAttempted = Integer.parseInt(parts[3]);
                    int codesDeciphered = Integer.parseInt(parts[4]);

                    Player player = new Player(username, bulls, cows, codesAttempted, codesDeciphered);
                    allPlayers.add(player);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error loading players: " + e.getMessage());
        }
    }

    public void addPlayer(Player p){
        allPlayers.add(p);
        savePlayers();
    }

    public void updatePlayer(Player player) {
        for (int i = 0; i < allPlayers.size(); i++) {
            if (allPlayers.get(i).getUsername().equals(player.getUsername())) {
                allPlayers.set(i, player);
                break;
            }
        }
        savePlayers();
    }

    public void savePlayers(){
        File directory = new File("src/main/resources");
        if (!directory.exists()) {
            directory.mkdirs();
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(PLAYERS_FILE))) {
            for (Player player : allPlayers) {
                writer.println(player.getUsername() + "," +
                        player.getBulls() + "," +
                        player.getCows() + "," +
                        player.getCodesAttempted() + "," +
                        player.getCodesDeciphered());
            }
        } catch (IOException e) {
            System.out.println("Error saving players: " + e.getMessage());
        }
    }
    

    public Player findPlayer(String username){
        for (Player player : allPlayers) {
            if (player.getUsername().equals(username)) {
                return player;
            }
        }
        return null;
    }

    public void showLeaderboard(){

        System.out.println("Top 10:");
        allPlayers.stream()
                .sorted(Comparator.comparingInt(Player::getCodesDeciphered).reversed()) // sorting function by highest codes
                .limit(10)
                .forEach(player -> System.out.println(player.getUsername() + " - " + player.getCodesDeciphered() + " codes deciphered"));
    }

    public int getAllPlayersBulls(){
        int allBulls = 0;
        for(Player player: allPlayers) {
            allBulls = allBulls + player.getBulls();
        }
        return allBulls;

    }

    public int getAllPlayersCows(){
        int allCows = 0;
        for(Player player: allPlayers) {
            allCows = allCows + player.getCows();
        }
        return allCows;
    }

    public int getAllPlayersCodesAttempted(){

        int allCodesA = 0;
        for(Player player: allPlayers) {
            allCodesA = allCodesA + player.getCodesAttempted();
        }
        return allCodesA;
    }

    public int getAllPlayersCodesDeciphered(){
        int allCodesD = 0;
        for(Player player: allPlayers) {
            allCodesD = allCodesD + player.getCodesDeciphered();
        }
        return allCodesD;
    }


}