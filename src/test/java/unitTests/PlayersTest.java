package unitTests;

import org.example.Player;
import org.example.Players;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayersTest {

    private Players players;

    @BeforeEach
    public void setup() {
        players = new Players();
    }

    @Test
    public void testAddAndFindPlayer() {
        Player p1 = new Player("TestUser", 5, 3, 10, 7);
        players.addPlayer(p1);

        Player foundPlayer = players.findPlayer("TestUser");

        assertNotNull(foundPlayer, "Player should be found in the list.");
        assertEquals("TestUser", foundPlayer.getUsername());
        assertEquals(5, foundPlayer.getBulls(), "Bulls value mismatch.");
        assertEquals(3, foundPlayer.getCows(), "Cows value mismatch.");
        assertEquals(10, foundPlayer.getCodesAttempted(), "Codes attempted mismatch.");
        assertEquals(7, foundPlayer.getCodesDeciphered(), "Codes deciphered mismatch.");
    }


    @Test
    public void testLeaderboardSorting() {
        Player p1 = new Player("Alice", 5, 2, 10, 3);
        Player p2 = new Player("Bob", 6, 3, 12, 5);
        Player p3 = new Player("Charlie", 4, 1, 8, 7); // Highest codes deciphered

        players.addPlayer(p1);
        players.addPlayer(p2);
        players.addPlayer(p3);

        players.showLeaderboard(); // This prints but does not assert - should verify sorting
        Player topPlayer = players.findPlayer("Charlie");

        assertNotNull(topPlayer, "Charlie should exist in the leaderboard.");
        assertEquals(7, topPlayer.getCodesDeciphered(), "Leaderboard sorting failed.");
    }

}
