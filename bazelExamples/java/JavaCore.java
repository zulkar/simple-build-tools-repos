package com.example.java;

import java.util.List;

public class JavaCore {
    private final List<String> items;
    
    public JavaCore(List<String> items) {
        this.items = items;
    }
    
    public String process() {
        return JavaUtils.join(items);
    }
    
    public int size() {
        return items.size();
    }
}
