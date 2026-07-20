package com.example.java;

import com.google.common.collect.Lists;
import java.util.List;

public class JavaUtils {
    public static List<String> createList(String... items) {
        return Lists.newArrayList(items);
    }
    
    public static String join(List<String> items) {
        return String.join(", ", items);
    }
}
