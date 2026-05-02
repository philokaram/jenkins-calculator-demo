package com.example;

public class Calculator {
    
    // Addition
    public int add(int a, int b) {
        return a + b;
    }
    
    // Subtraction
    public int subtract(int a, int b) {
        return a - b;
    }
    
    // Multiplication
    public int multiply(int a, int b) {
        return a * b;
    }
    
    // Division
    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }
    
    // Power
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
    
    // Square Root
    public double squareRoot(double number) {
        if (number < 0) {
            throw new IllegalArgumentException("Cannot calculate square root of negative number");
        }
        return Math.sqrt(number);
    }
    
    // Modulo
    public int modulo(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot perform modulo by zero");
        }
        return a % b;
    }
}