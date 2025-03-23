package unitTests;

import org.example.Game;
import org.example.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;


public class GameTest {

    @Test
    public void checkIfExists(){
        Game game = new Game(new Player("test"));
        Game game1 = new Game(new Player("test1"), "number");
        assertNotNull(game);
        assertNotNull(game1);
    }

    @Test
    public void hintTest(){

    }

    @Test
    public void loadPlayerTest(){

    }

    @Test
    public void getcode(){

    }

    @Test
    public void guessTest(){

    }

    @Test
    public void playGame(){

    }

    @Test
    public void bullsTest(){

    }

    @Test
    public void cowsTest(){

    }

    @Test
    public void saveGameTest() {

    }

    @Test
    public void loadGameTest(){

    }

    @Test
    public void solutionsTest(){

    }
}
