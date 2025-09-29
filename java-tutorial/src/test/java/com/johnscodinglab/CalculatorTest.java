package test.java.com.johnscodinglab;

import com.johnscodinglab.Calculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    @Test
    void canAddNumbers() {
        Calculator underTest = new Calculator();
        int num1 = 10;
        int num2 = 20;
        int result = underTest.add(num1, num2);
        assertEquals(30, result);
    }
}
