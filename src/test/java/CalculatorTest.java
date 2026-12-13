import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    @Test
    void performsFourOperationsInOrder() {
        assertEquals(List.of("12.0", "10.0", "30.0", "6.0"),
                runCalculator("8 + 4 - 2 * 3 / 5 s"));
    }

    @Test
    void resetsAndExitsRegardlessOfLetterCase() {
        assertEquals(List.of("5.0", "10.0"),
                runCalculator("10 C 3 + 2 c 11 - 1 S + 900"));
    }

    @Test
    void keepsTheResultAfterInvalidOperations() {
        assertEquals(List.of(
                "Ошибка: попытка деления на ноль",
                "Ошибка: неизвестная операция",
                "14.0"), runCalculator("12 / 0 ? 5 + 2 s"));
    }

    private List<String> runCalculator(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (PrintStream capturedOut = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(capturedOut);
            Calculator.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        return output.toString(StandardCharsets.UTF_8).lines().toList();
    }
}
