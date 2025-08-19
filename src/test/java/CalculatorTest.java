import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private final Calculator calc = Calculator.instance.get();

    @Test
    public void testPlus_validArguments_returnsSum() {
        // given:
        int x = 5;
        int y = 3;
        // when:
        int result = calc.plus.apply(x, y);
        // then:
        assertEquals(8, result, "5 + 3 должно быть 8");
    }

    @Test
    public void testDevide_byZero_returnsZero() {
        int x = 10;
        int y = 0;
        int result = calc.devide.apply(x, y);
        assertEquals(0, result, "При делении на 0 должно возвращаться 0");
    }

    @Test
    public void testDevide_byNonZero_returnsCorrectDivision() {
        int x = 10;
        int y = 2;
        int result = calc.devide.apply(x, y);
        assertEquals(5, result, "10 / 2 должно быть 5");
    }

    @Test
    public void testPow_positiveNumber_returnsSquare() {
        int x = 4;
        int result = calc.pow.apply(x);
        assertEquals(16, result, "4 в квадрате должно быть 16");
    }

    @Test
    public void testAbs_negativeNumber_returnsPositive() {
        int x = -7;
        int result = calc.abs.apply(x);
        assertEquals(7, result, "Модуль -7 должен быть 7");
    }

    @Test
    public void testAbs_positiveNumber_returnsSame() {
        int x = 5;
        int result = calc.abs.apply(x);
        assertEquals(5, result, "Модуль 5 должен быть 5");
    }

    @Test
    public void testIsPositive_positiveNumber_returnsTrue() {
        int x = 5;
        boolean result = calc.isPositive.test(x);
        assertTrue(result, "5 — положительное число");
    }

    @Test
    public void testIsPositive_negativeNumber_returnsFalse() {
        int x = -3;
        boolean result = calc.isPositive.test(x);
        assertFalse(result, "-3 — не положительное");
    }

    @Test
    public void testIsNotZero_nonZero_returnsTrue() {
        int x = 10;
        boolean result = calc.isNotZero.test(x);
        assertTrue(result, "10 ≠ 0 → true");
    }

    @Test
    public void testIsNotZero_zero_returnsFalse() {
        int x = 0;
        boolean result = calc.isNotZero.test(x);
        assertFalse(result, "0 == 0 → false");
    }
}