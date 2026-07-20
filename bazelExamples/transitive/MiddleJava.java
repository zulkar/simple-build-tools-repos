package com.example.transitive;

import java.util.List;

public class MiddleJava {
    private final List<String> items;
    
    public MiddleJava(List<String> items) {
        this.items = items;
    }
    
    public List<String> getItems() {
        return items;
    }
    
    public static MiddleJava create(List<String> items) {
        return new MiddleJava(BaseJava.createBaseList(items.toArray(new String[0])));
    }
}
