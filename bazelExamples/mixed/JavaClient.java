package com.example.mixed;

import java.util.List;

public class JavaClient {
    private final KotlinHelper helper;
    
    public JavaClient() {
        this.helper = KotlinHelper.INSTANCE;
    }
    
    public String format(String message) {
        return helper.formatMessage(message);
    }
    
    public int calculate(int a, int b) {
        return helper.addNumbers(a, b);
    }
    
    public List<String> createList(String... items) {
        return helper.createList(items);
    }
}
