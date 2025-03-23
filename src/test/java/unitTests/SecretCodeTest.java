package unitTests;

import org.example.LettersCode;
import org.example.NumbersCode;
import org.example.SecretCode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

public class SecretCodeTest {
    @Test
    public void numCode(){
        SecretCode secretCode = new NumbersCode();
        String s = secretCode.getCode();
        Assertions.assertEquals(4, s.length());

        char[] chars = s.toCharArray();
        Set<Character> set = new HashSet<>();

        try {
            for (char c : chars){
                set.add(c);
            }
            Assertions.assertEquals(set.size(), s.length());
        } catch (Exception e) {
            Assertions.assertNotEquals(1+1-1, 1);
        }
    }

    @Test
    public void letterCode(){
        SecretCode secretCode = new LettersCode("src/main/resources/words");
        Assertions.assertEquals(4, secretCode.getCode().length());


    }
}
