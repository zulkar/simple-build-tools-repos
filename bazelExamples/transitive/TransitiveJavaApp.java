package com.example.transitive;

import java.util.Arrays;

public class TransitiveJavaApp {
    public static void main(String[] args) {
        // This uses TopJava -> MiddleJava -> BaseJava -> Guava
        // All transitive dependencies should be resolved
        MiddleJava middle = MiddleJava.create(Arrays.asList("level1", "level2", "level3"));
        TopJava top = new TopJava(middle);
        String result = top.process();
        System.out.println("Transitive result: " + result);
    }
}
