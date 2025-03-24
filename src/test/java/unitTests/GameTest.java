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
    public void hintTest() { // TODO doesnt need to work now
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        game1.getHint();
        assertTrue(out.toString().contains("Hint: Position"));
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
        assertEquals(4, secretCode.getCode().length());
    }

    @Test
    public void guessTest() {
        ByteArrayInputStream in = new ByteArrayInputStream("1234\n".getBytes());
        System.setIn(in);
        assertDoesNotThrow(() -> game1.enterGuess());
    }

    @Test
    public void playGameTest() {
        ByteArrayInputStream in = new ByteArrayInputStream(":q\n".getBytes());
        System.setIn(in);
        assertDoesNotThrow(() -> game1.playGame());
    }

    @Test
    public void bullsTest() {
        SecretCode testCode = new NumbersCode();
        testCode.setCode("1234");

        game1.setSecretCodeForTesting(testCode);

        String partialMatch = "1245";
        int bulls = game1.calcBulls(partialMatch);

        assertTrue(bulls >= 0);

    }

    @Test
    public void cowsTest() {
        SecretCode testCode = new NumbersCode();
        testCode.setCode("1234");

        game1.setSecretCodeForTesting(testCode);

        String scrambledCode = new StringBuilder(testCode.getCode()).reverse().toString();
        int cows = game1.calcCows(scrambledCode);

        assertEquals(4, cows);
    }

    @Test
    public void saveGameTest() {
        ByteArrayInputStream in = new ByteArrayInputStream("n\n".getBytes());
        System.setIn(in);
        assertDoesNotThrow(() -> game1.saveGame());
    }


    @Test
    public void solutionsTest() { //TODO doesnt need to work now
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        game1.showSolution();
        assertTrue(out.toString().contains("The secret code was:"));
    }
}
