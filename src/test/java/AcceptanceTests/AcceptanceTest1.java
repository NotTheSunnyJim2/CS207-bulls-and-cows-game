package AcceptanceTests;

import org.example.*;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class AcceptanceTest1 {
    @Test
    public void testRequestLettersSecretCode() {
        // Given there are words stored
        Player player = new Player("TestPlayer");
        Game game = new Game(player, "letter");

        // When player requests a code
        SecretCode secretCode = game.requestCode();

        // word code returned
        assertNotNull(secretCode.getCode());
        assertTrue(secretCode.getCode().matches("[a-zA-Z]+")); // is a word

        // player code attempted ++
        assertTrue(player.getCodesAttempted() > 0);
    }

    @Test
    public void testRequestNumbersSecretCode() {
        // Given the player has opened the program
        Game game = new Game(new Player("TestPlayer"), "number");

        // When player requests a code
        SecretCode secretCode = game.requestCode();

        // number code is returned
        assertNotNull(secretCode.getCode());
        assertTrue(secretCode.getCode().matches("\\d{4}")); // 4 digit
    }

}
