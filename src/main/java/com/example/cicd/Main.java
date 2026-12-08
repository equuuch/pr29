package com.example.cicd;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("CI/CD Demo Calculator:");
        System.out.println("10 + 5 = " + calculator.add(10, 5));
        System.out.println("10 - 5 = " + calculator.subtract(10, 5));
        System.out.println("10 * 5 = " + calculator.multiply(10, 5));
        System.out.println("10 / 5 = " + calculator.divide(10, 5));
        System.out.println("10 четное? " + calculator.isEven(10));
    }
}
