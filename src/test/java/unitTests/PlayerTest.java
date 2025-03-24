package unitTests;

import org.example.Player;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PlayerTest { // made by craig
    @Test
    public void Username(){

        Player player = new Player("Test");
        String uName = player.getUsername();
        Assertions.assertEquals("Test" , uName);
    }

    @Test
    public void statsTest(){
        Player player = new Player("Test1");

        int BullsT = player.getBulls();
        int CowsT = player.getCows() ;
        int CodesAt = player.getCodesAttempted();
        int CodesDe = player.getCodesDeciphered() ;

        Assertions.assertEquals(0, BullsT);
        Assertions.assertEquals(0, CowsT);
        Assertions.assertEquals( 0,CodesAt);
        Assertions.assertEquals( 0,CodesDe);

        System.out.println(player.getUsername() + " Stats:");
        System.out.println("Codes Deciphered: " + CodesDe);
        System.out.println("Codes Attempted: " + CodesAt);
        System.out.println("Number of Bulls: " + BullsT);
        System.out.println("Number of Cows: " + CowsT);

    }
}
