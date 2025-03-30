package unitTests;

import org.example.Game;
import org.example.NumbersCode;
import org.example.Player;
import org.example.SecretCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest { // made by ross

    private Game game;
    private Game game1;

    @BeforeEach
    public void setUp() {
        Player player = new Player("PlayerTest");
        Player player1 = new Player("PlayerTest1");
        game = new Game(player, "w");
        game1 = new Game(player1, "n");
    }

    @Test
    public void checkIfExists() {
        assertNotNull(game);
        assertNotNull(game1);
    }


    @Test
    public void loadPlayerTest() {
        Player player = new Player("PlayerTest1");
        assertNotNull(player);
        assertEquals("PlayerTest1", player.getUsername());
    }

    @Test
    public void getCodeTest() {
        SecretCode secretCode = game1.requestCode();
        assertNotNull(secretCode);
        assertNotNull(secretCode.getCode());
        assertEquals(8, secretCode.getCode().length());
    }

    @Test
    public void playGameTest() {
        ByteArrayInputStream in = new ByteArrayInputStream(":q\n".getBytes());
        System.setIn(in);
        assertDoesNotThrow(() -> game1.playGame());
    }

}
