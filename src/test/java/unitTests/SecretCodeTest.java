package unitTests;

import org.example.LettersCode;
import org.example.NumbersCode;
import org.example.SecretCode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class SecretCodeTest {
    @Test
    void testSetAndGetCode() {
        SecretCode secretCode = new SecretCode();
        String expected = "testcode123";

        secretCode.setCode(expected);
        String actual = secretCode.getCode();

        assertEquals(expected, actual);
    }

    @Test
    void testConstructorGeneratesEightDigitCode() {
        NumbersCode numbersCode = new NumbersCode();
        String code = numbersCode.getCode();

        assertEquals(8, code.length());
    }

    @Test
    void testFirstDigitIsNotZero() {
        NumbersCode numbersCode = new NumbersCode();
        String code = numbersCode.getCode();

        assertNotEquals('0', code.charAt(0));
    }

    @Test
    void testAllDigitsAreUnique() {
        NumbersCode numbersCode = new NumbersCode();
        String code = numbersCode.getCode();

        Set<Character> uniqueDigits = new HashSet<>();
        for (char digit : code.toCharArray()) {
            uniqueDigits.add(digit);
        }
        assertEquals(8, uniqueDigits.size());
    }

    @Test
    void testCodeConsistsOnlyOfDigits() {
        NumbersCode numbersCode = new NumbersCode();
        String code = numbersCode.getCode();

        assertTrue(code.matches("\\d{8}"));
    }

    @Test
    void testMultipleInstancesGenerateDifferentCodes() {
        NumbersCode code1 = new NumbersCode();
        NumbersCode code2 = new NumbersCode();

        assertNotEquals(code1.getCode(), code2.getCode());
    }

    @Test
    void testInheritanceButOverridesGetCode() {
        SecretCode secretCode = new NumbersCode();

        assertNotNull(secretCode.getCode());
        assertEquals(8, secretCode.getCode().length());
    }

    @TempDir
    Path tempDir;

    @Test
    void testConstructorReadsFromFile() throws Exception {
        File tempFile = tempDir.resolve("codes.txt").toFile();
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write("CODE1\n");
            writer.write("CODE2\n");
            writer.write("CODE3\n");
        }

        LettersCode lettersCode = new LettersCode(tempFile.getAbsolutePath());

        String code = lettersCode.getCode();
        assertNotNull(code, "Code should not be null");
        assertTrue(code.equals("CODE1") || code.equals("CODE2") || code.equals("CODE3"));
    }

    @Test
    void testEmptyFile() throws Exception {
        File tempFile = tempDir.resolve("empty.txt").toFile();
        tempFile.createNewFile();

        Exception e = assertThrows(IndexOutOfBoundsException.class, () -> new LettersCode(tempFile.getAbsolutePath()));
    }

    @Test
    void testFileNotFound() {
        String nonExistentFile = "this_file_does_not_exist.txt";

        assertDoesNotThrow(() -> {
            new LettersCode(nonExistentFile);
        });
    }

    @Test
    void testInheritanceFromSecretCode() throws Exception {
        File tempFile = tempDir.resolve("inheritance_test.txt").toFile();
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write("TEST_CODE\n");
        }

        LettersCode lettersCode = new LettersCode(tempFile.getAbsolutePath());
        SecretCode secretCode = lettersCode;

        assertEquals("TEST_CODE", secretCode.getCode());
    }
}
