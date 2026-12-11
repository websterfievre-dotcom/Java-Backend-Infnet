package tp4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ScientificCalculatorTest {
    private ScientificCalculator calculator;
    private static final double DELTA = 0.000001;

    // Exercício 4: fixture reutilizada; uma nova instância antes de cada teste.
    @BeforeEach
    void setUp() {
        calculator = new ScientificCalculator();
    }

    // Operações aritméticas
    // Exercício 2: verificar a soma de dois números.
    @Test
    void testAddition() {
        assertEquals(8.0, calculator.add(5, 3), DELTA);
    }

    // Exercício 3: aplicar as quatro fases do teste.
    @Test
    void testSubtract() {
        // Setup: calculadora inicializada pelo BeforeEach.
        double a = 10.0;
        double b = 4.0;
        // Execution
        double resultado = calculator.subtract(a, b);
        // Assertion
        assertEquals(6.0, resultado, DELTA);
        // Teardown: não necessário, pois não há recursos externos.
    }

    @Test
    void testMultiplyTwoPositiveNumbers() {
        assertEquals(12, calculator.multiply(3, 4), DELTA);
    }

    @Test
    void testDivideByNonZero() {
        assertEquals(2.5, calculator.divide(5, 2), DELTA);
    }

    @Test
    void testPowerPositiveExponent() {
        assertEquals(8, calculator.power(2, 3), DELTA);
    }

    // Funções científicas: exercícios 5 e 8.
    @Test
    void testSquareRootPositive() {
        assertEquals(4, calculator.squareRoot(16), DELTA);
    }

    @Test
    void testSquareRootZero() {
        assertEquals(0, calculator.squareRoot(0), DELTA);
    }

    @Test
    void testLogPositiveNumbers() {
        assertEquals(0, calculator.log(1), DELTA);
        assertEquals(1, calculator.log(Math.E), DELTA);
        assertEquals(2.302585092994046, calculator.log(10), DELTA);
    }

    // Funções trigonométricas: exercício 8.
    @Test
    void testSinCommonAngles() {
        assertEquals(0.5, calculator.sin(30), DELTA);
        assertEquals(1, calculator.sin(90), DELTA);
        assertEquals(0, calculator.sin(180), DELTA);
    }

    @Test
    void testCosCommonAngles() {
        assertEquals(1, calculator.cos(0), DELTA);
        assertEquals(0.5, calculator.cos(60), DELTA);
        assertEquals(0, calculator.cos(90), DELTA);
    }

    // Cenários de erro: exercícios 6 e 7.
    @Test
    void testSquareRootNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.squareRoot(-4));
    }

    @Test
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }

    @Test
    void testLogZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.log(0));
    }

    @Test
    void testLogNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.log(-1));
    }
}
