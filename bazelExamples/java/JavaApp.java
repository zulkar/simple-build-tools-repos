package com.example.java;

import com.google.common.base.Strings;

public class JavaApp {
    public static void main(String[] args) {
        JavaCore core = new JavaCore(JavaUtils.createList("Hello", "World", "Bazel"));
        String result = core.process();
        
        if (!Strings.isNullOrEmpty(result)) {
            System.out.println("Result: " + result);
        }
    }
}
