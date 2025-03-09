package org.example;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class Players {

    private ArrayList<Player> allPlayers;
    private String playersFile;

    Players(){
        // temporart data
        allPlayers = new ArrayList<>();
        allPlayers.add(new Player("Player1"));
        allPlayers.add(new Player("Player2"));
        allPlayers.add(new Player("Player3"));
        allPlayers.add(new Player("Player4"));
        allPlayers.add(new Player("Player5"));
        allPlayers.add(new Player("Player6"));
        allPlayers.add(new Player("Player7"));
        allPlayers.add(new Player("Player8"));
    }
    public void addPlayer(Player p){
        allPlayers.add(p);
    }

    public void savePlayer(){
        //TODO
    }

    public Player findPlayer(String username){
        try {

            for (Player p : allPlayers) {
                if (p.getUsername().equals(username)) {
                    return p;
                }

            }
        } catch (Exception e) {
            throw new NoSuchElementException(e);
        }
        return null;
    }

    public void /* int */ getAllPlayersBulls(){
        //TODO
    }

    public void /* int */ getAllPlayersCows(){
        //TODO
    }

    public void /* int */ getAllPlayersCodesAttempted(){
        //TODO
    }

    public void /* int */ getAllPlayersCOdesDeciphered(){
        //TODO
    }

}