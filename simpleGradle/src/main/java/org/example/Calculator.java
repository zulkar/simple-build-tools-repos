package org.example;

/**
 * Calculator class for testing method calls and evaluation
 */
public class Calculator {
    
    public static int add(int a, int b) {
        int result = a + b;
        return result;
    }
    
    public static int subtract(int a, int b) {
        int result = a - b;
        return result;
    }
    
    public static int multiply(int a, int b) {
        int result = a * b;
        return result;
    }
    
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        double result = a / b;
        return result;
    }
    
    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    public static String evaluateExpression(String expression) {
        // Simple expression evaluator for testing
        try {
            if (expression.contains("+")) {
                String[] parts = expression.split("\\+");
                int sum = 0;
                for (String part : parts) {
                    sum += Integer.parseInt(part.trim());
                }
                return String.valueOf(sum);
            } else if (expression.contains("-")) {
                String[] parts = expression.split("-");
                int result = Integer.parseInt(parts[0].trim());
                for (int i = 1; i < parts.length; i++) {
                    result -= Integer.parseInt(parts[i].trim());
                }
                return String.valueOf(result);
            }
            return "Invalid expression";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}

