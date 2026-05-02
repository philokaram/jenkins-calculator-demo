package com.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Calculator Tests")
public class CalculatorTest {
    
    private Calculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }
    
    @Test
    @DisplayName("Test Addition")
    void testAdd() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(0, calculator.add(-2, 2));
        assertEquals(-5, calculator.add(-2, -3));
        assertEquals(100, calculator.add(50, 50));
    }
    
    @Test
    @DisplayName("Test Subtraction")
    void testSubtract() {
        assertEquals(2, calculator.subtract(5, 3));
        assertEquals(-5, calculator.subtract(0, 5));
        assertEquals(10, calculator.subtract(5, -5));
    }
    
    @Test
    @DisplayName("Test Multiplication")
    void testMultiply() {
        assertEquals(15, calculator.multiply(3, 5));
        assertEquals(0, calculator.multiply(0, 10));
        assertEquals(-10, calculator.multiply(-2, 5));
    }
    
    @Test
    @DisplayName("Test Division")
    void testDivide() {
        assertEquals(2.0, calculator.divide(10, 5));
        assertEquals(2.5, calculator.divide(5, 2));
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }
    
    @Test
    @DisplayName("Test Power")
    void testPower() {
        assertEquals(8.0, calculator.power(2, 3));
        assertEquals(1.0, calculator.power(5, 0));
        assertEquals(0.25, calculator.power(2, -2));
    }
    
    @Test
    @DisplayName("Test Square Root")
    void testSquareRoot() {
        assertEquals(4.0, calculator.squareRoot(16));
        assertEquals(0.0, calculator.squareRoot(0));
        assertThrows(IllegalArgumentException.class, () -> calculator.squareRoot(-1));
    }
    
    @Test
    @DisplayName("Test Modulo")
    void testModulo() {
        assertEquals(1, calculator.modulo(10, 3));
        assertEquals(0, calculator.modulo(10, 2));
        assertThrows(IllegalArgumentException.class, () -> calculator.modulo(10, 0));
    }
}