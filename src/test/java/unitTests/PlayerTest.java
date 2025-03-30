package unitTests;

import org.example.Player;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void testDefaultConstructor() {
        Player player = new Player("testUser");

        assertEquals("testUser", player.getUsername());
        assertEquals(0, player.getBulls());
        assertEquals(0, player.getCows());
        assertEquals(0, player.getCodesAttempted());
        assertEquals(0, player.getCodesDeciphered());
    }

    @Test
    void testParameterizedConstructor() {
        Player player = new Player("testUser", 5, 3, 10, 2);

        assertEquals("testUser", player.getUsername());
        assertEquals(5, player.getBulls());
        assertEquals(3, player.getCows());
        assertEquals(10, player.getCodesAttempted());
        assertEquals(2, player.getCodesDeciphered());
    }

    @Test
    void testUpdateBulls() {
        Player player = new Player("testUser");

        player.updateBulls(3);

        assertEquals(3, player.getBulls());

        player.updateBulls(2);

        assertEquals(5, player.getBulls());
    }

    @Test
    void testUpdateCows() {
        Player player = new Player("testUser");

        player.updateCows(4);

        assertEquals(4, player.getCows());

        player.updateCows(3);

        assertEquals(7, player.getCows());
    }

    @Test
    void testIncrementCodesAttempted() {
        Player player = new Player("testUser");

        player.incrementCodesAttempted();

        assertEquals(1, player.getCodesAttempted());

        player.incrementCodesAttempted();

        assertEquals(2, player.getCodesAttempted());
    }

    @Test
    void testIncrementCodesDeciphered() {
        Player player = new Player("testUser");

        player.incrementCodesDeciphered();
        assertEquals(1, player.getCodesDeciphered());

        player.incrementCodesDeciphered();
        assertEquals(2, player.getCodesDeciphered());
    }

    @Test
    void testGetUsername() {
        Player player = new Player("testUsername");
        assertEquals("testUsername", player.getUsername());

        Player player2 = new Player("anotherUsername");
        assertEquals("anotherUsername", player2.getUsername());
    }

    @Test
    void testGetBulls() {
        Player player = new Player("testUser", 7, 0, 0, 0);
        assertEquals(7, player.getBulls());
    }

    @Test
    void testGetCows() {
        Player player = new Player("testUser", 0, 9, 0, 0);
        assertEquals(9, player.getCows());
    }

    @Test
    void testGetCodesAttempted() {
        Player player = new Player("testUser", 0, 0, 15, 0);
        assertEquals(15, player.getCodesAttempted());
    }

    @Test
    void testGetCodesDeciphered() {
        Player player = new Player("testUser", 0, 0, 0, 12);
        assertEquals(12, player.getCodesDeciphered());
    }

    @Test
    void testSetCodesAttempted() {
        Player player = new Player("testUser");
        player.setCodesAttempted(25);

        assertEquals(25, player.getCodesAttempted());

        player.setCodesAttempted(10);

        assertEquals(10, player.getCodesAttempted());
    }

    @Test
    void testSetCodesDeciphered() {
        Player player = new Player("testUser");

        player.setCodesDeciphered(8);

        assertEquals(8, player.getCodesDeciphered());

        player.setCodesDeciphered(5);

        assertEquals(5, player.getCodesDeciphered());
    }

    @Test
    void testIntegration() {
        Player player = new Player("gamer123");

        player.incrementCodesAttempted();
        player.updateBulls(2);
        player.updateCows(1);

        player.incrementCodesAttempted();
        player.updateBulls(3);
        player.updateCows(0);

        player.incrementCodesAttempted();
        player.updateBulls(4);
        player.updateCows(0);
        player.incrementCodesDeciphered();

        assertEquals("gamer123", player.getUsername());
        assertEquals(9, player.getBulls());  // 2 + 3 + 4
        assertEquals(1, player.getCows());   // 1 + 0 + 0
        assertEquals(3, player.getCodesAttempted());
        assertEquals(1, player.getCodesDeciphered());
    }
}