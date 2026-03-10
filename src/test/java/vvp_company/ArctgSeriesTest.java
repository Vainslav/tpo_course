package vvp_company;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Random;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ArctgSeries")
class ArctgSeriesTest {

    private static final double EPS_HIGH = 1e-10;
    private static final double EPS_MED  = 1e-6;
    private static final double EPS_LOW  = 1e-4;
    private static final int NUMBER_OF_TERMS = 100;
    private static final Random RANDOM = new Random();

    static Stream<Arguments> functionData() {
        return RANDOM.doubles().limit(50).map((d) -> d*(10 + 10) + 1 - 10).mapToObj(Arguments::of);
    }


    @Test
    @DisplayName("arctg(0) = 0")
    void testZero() {
        assertEquals(0.0, ArctgSeries.compute(0.0, NUMBER_OF_TERMS), EPS_HIGH,
                "arctg(0) должен быть точно равен 0");
    }

    @Test
    @DisplayName("arctg(1) = π/4")
    void testPiOver4() {
        assertEquals(Math.PI / 4, ArctgSeries.compute(1.0, NUMBER_OF_TERMS*100), EPS_LOW,
                "arctg(1) = π/4 ≈ 0.7854");
    }

    @Test
    @DisplayName("arctg(-1) = -π/4")
    void testMinusPiOver4() {
        assertEquals(-Math.PI / 4, ArctgSeries.compute(-1.0, NUMBER_OF_TERMS*100), EPS_LOW,
                "arctg(-1) = -π/4");
    }

    @Test
    @DisplayName("arctg(-√3) = -π/3")
    void testMinusPiOver3() {
        var x = -Math.sqrt(3);
        assertEquals(-Math.PI / 3, ArctgSeries.compute(x, NUMBER_OF_TERMS), EPS_MED,
                "arctg(tan 60°) = π/3 (формула приведения)");
    }

    @Test
    @DisplayName("arctg(√3) = π/3")
    void testPiOver3() {
        var x = Math.sqrt(3);
        assertEquals(Math.PI / 3, ArctgSeries.compute(x, NUMBER_OF_TERMS), EPS_MED,
                "arctg(tan 60°) = π/3 (формула приведения)");
    }

    @ParameterizedTest(name = "Сравнение с math.atan()")
    @MethodSource("functionData")
    void testMathAtan(double x) {
        assertEquals(Math.atan(x), ArctgSeries.compute(x, NUMBER_OF_TERMS*100), EPS_MED,
                "atan(x) = ArctgSeries.compute(x, NUMBER_OF_TERMS)");
    }

    @ParameterizedTest(name = "Нечётность: arctg(-x) = -arctg(x)")
    @MethodSource("functionData")
    void testOddFunction(double x) {
        assertEquals(
                -ArctgSeries.compute(x, NUMBER_OF_TERMS),
                ArctgSeries.compute(-x, NUMBER_OF_TERMS),
                EPS_HIGH,
                () -> String.format("arctg(-%.1f) должен быть равен -arctg(%.1f)", x, x)
        );
    }

    @Test
    @DisplayName("Монотонная сходимость: больше членов — точнее")
    void testConvergenceIsMonotone() {
        var ref = Math.atan(0.7);
        var err5  = Math.abs(ArctgSeries.compute(0.7, 5)  - ref);
        var err20 = Math.abs(ArctgSeries.compute(0.7, 20) - ref);
        var err50 = Math.abs(ArctgSeries.compute(0.7, 50) - ref);

        assertTrue(err5 > err20, "5 членов менее точно, чем 20");
        assertTrue(err20 > err50 || err50 < EPS_HIGH, "20 членов менее точно, чем 50");
    }

    @Test
    @DisplayName("Предел x → +∞: arctg(x) → π/2")
    void testLimitPlusInfinity() {
        assertEquals(Math.PI / 2, ArctgSeries.compute(1_000000000000.0, NUMBER_OF_TERMS * 10), EPS_HIGH,
                "При x = 1_000_000_000_000 arctg(x) ≈ π/2");
    }

    @Test
    @DisplayName("Предел x → -∞: arctg(x) → -π/2")
    void testLimitMinusInfinity() {
        assertEquals(-Math.PI / 2, ArctgSeries.compute(-1_000000000000.0, NUMBER_OF_TERMS), EPS_HIGH,
                "При x = -1_000_000_000_000 arctg(x) ≈ -π/2");
    }

    @Test
    @DisplayName("Исключение при terms <= 0")
    void testInvalidTerms() {
        assertThrows(IllegalArgumentException.class,
                () -> ArctgSeries.compute(1.0, 0),
                "Нулевое число членов должно вызывать IllegalArgumentException");

        assertThrows(IllegalArgumentException.class,
                () -> ArctgSeries.compute(1.0, -5),
                "Отрицательное число членов должно вызывать IllegalArgumentException");
    }
}
