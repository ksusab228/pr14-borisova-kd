package ru.edu.pr11;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class BonusCalculatorTest {
    private final BonusCalculator calculator = new BonusCalculator();

    @ParameterizedTest
    @CsvSource({"79.99,5000", "80.00,15000", "80.01,15000"})
    void kpiBoundary(double kpi, double expected) {
        var p = new EmployeePerformance(100000, kpi, 4, 2);
        assertEquals(expected, calculator.calculate(p), 0.01);
    }

    @Test
    void belowKpi() {
        var p = new EmployeePerformance(100000, 79.99, 4, 2);
        assertEquals(5000, calculator.calculate(p), 0.01);
    }

    @Test
    void exactKpi() {
        var p = new EmployeePerformance(100000, 80.00, 4, 2);
        assertEquals(15000, calculator.calculate(p), 0.01);
    }

    @Test
    void combined() {
        var p = new EmployeePerformance(100000, 100, 5, 6);
        assertEquals(22000, calculator.calculate(p), 0.01);
    }

    @Test
    void halfSalary() {
        var p = new EmployeePerformance(50000, 90, 3, 3);
        assertEquals(7500, calculator.calculate(p), 0.01);
    }

    @Test
    void ratingFive() {
        var p = new EmployeePerformance(100000, 70, 5, 2);
        assertEquals(10000, calculator.calculate(p), 0.01);
    }

    @Test
    void sixYears() {
        var p = new EmployeePerformance(100000, 70, 3, 6);
        assertEquals(7000, calculator.calculate(p), 0.01);
    }

    @Test
    void negativeKpi() {
        var p = new EmployeePerformance(100000, -1, 4, 2);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void negativeSalaryMustBeRejected() {
        var p = new EmployeePerformance(-1, 80, 4, 2);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void lowRating() {
        var p = new EmployeePerformance(100000, 80, 0, 2);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void highRating() {
        var p = new EmployeePerformance(100000, 80, 6, 2);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void negativeYears() {
        var p = new EmployeePerformance(100000, 80, 4, -1);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void zeroSalary() {
        var p = new EmployeePerformance(0, 80, 4, 2);
        assertEquals(0, calculator.calculate(p), 0.01);
    }

    @Test
    void fiveYears() {
        var p = new EmployeePerformance(100000, 80, 4, 5);
        assertEquals(15000, calculator.calculate(p), 0.01);
    }

    @Test
    void sixYearsHigh() {
        var p = new EmployeePerformance(100000, 80, 4, 6);
        assertEquals(17000, calculator.calculate(p), 0.01);
    }

    @Test
    void aboveKpi() {
        var p = new EmployeePerformance(100000, 80.01, 4, 2);
        assertEquals(15000, calculator.calculate(p), 0.01);
    }

    @Test
    void minimum() {
        var p = new EmployeePerformance(100000, 0, 1, 0);
        assertEquals(5000, calculator.calculate(p), 0.01);
    }

    @Test
    void tooHighKpi() {
        var p = new EmployeePerformance(100000, 101, 4, 2);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void oneYear() {
        var p = new EmployeePerformance(100000, 50, 2, 1);
        assertEquals(5000, calculator.calculate(p), 0.01);
    }

    @Test
    void fifteenYears() {
        var p = new EmployeePerformance(100000, 80, 4, 15);
        assertEquals(17000, calculator.calculate(p), 0.01);
    }

    @Test
    void sixteenYears() {
        var p = new EmployeePerformance(100000, 80, 4, 16);
        assertEquals(20000, calculator.calculate(p), 0.01);
    }

    @Test
    void seniorLowKpi() {
        var p = new EmployeePerformance(50000, 70, 3, 20);
        assertEquals(5000, calculator.calculate(p), 0.01);
    }

    @Test
    void addFullBonusTest() {
        var p = new EmployeePerformance(100000, 100, 5, 16);
        assertEquals(25000, calculator.calculate(p), 0.01);
    }
}
