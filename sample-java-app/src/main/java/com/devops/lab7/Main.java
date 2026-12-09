package com.devops.lab7;

/**
 * Entry point for DevOps Lab 7 CI Pipeline Demo.
 */
public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("DevOps Lab 7 - CI Pipeline Demo");
        System.out.println("2 + 3 = " + calc.add(2, 3));
        System.out.println("10 - 4 = " + calc.subtract(10, 4));
        System.out.println("6 * 7 = " + calc.multiply(6, 7));
        System.out.println("9 / 2 = " + calc.divide(9, 2));
        System.out.println("isPositive(5) = " + calc.isPositive(5));
    }
}
