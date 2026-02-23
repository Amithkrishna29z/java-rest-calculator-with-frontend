package com.amith.calculator.model;

/**
 * Calculator Model class that contains the core business logic for arithmetic
 * operations.
 * This class is responsible for performing addition, subtraction,
 * multiplication, and division.
 */
public class CalculatorModel {

    /**
     * Adds two numbers.
     * 
     * @param a the first number
     * @param b the second number
     * @return the sum of a and b
     */
    public double add(double a, double b) {
        return (a + b);
    }

    /**
     * Subtracts the second number from the first number.
     * 
     * @param a the minuend
     * @param b the subtrahend
     * @return the result of a - b
     */
    public double sub(double a, double b) {
        return (a - b);
    }

    /**
     * Multiplies two numbers.
     * 
     * @param a the first factor
     * @param b the second factor
     * @return the product of a and b
     */
    public double mul(double a, double b) {
        return (a * b);
    }

    /**
     * Divides the first number by the second number.
     * 
     * @param a the dividend
     * @param b the divisor
     * @return the result of a / b
     * @throws ArithmeticException if b is 0
     */
    public double div(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return (a / b);
    }
}