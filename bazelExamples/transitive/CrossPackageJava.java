package com.example.transitive;

import com.example.java.JavaCore;
import com.example.java.JavaUtils;

public class CrossPackageJava {
    public static void main(String[] args) {
        // Uses //java:java_core which has transitive deps on //java:java_utils and guava
        JavaCore core = new JavaCore(JavaUtils.createList("cross", "package", "test"));
        String result = core.process();
        System.out.println("Cross-package result: " + result);
    }
}
