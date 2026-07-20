package com.example.transitive;

import java.util.List;

public class TopJava {
    private final MiddleJava middle;
    
    public TopJava(MiddleJava middle) {
        this.middle = middle;
    }
    
    public String process() {
        List<String> items = middle.getItems();
        return String.join(" -> ", items);
    }
}
