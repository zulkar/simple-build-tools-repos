package org.example;

public class Main {
    public static void main(String[] args) {
        var totalProduct = 0;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                int product = i * j;
                totalProduct += product;
                System.out.println("Nested loop: i=" + i + ", j=" + j + ", product=" + product);
            }
        }
    }
}