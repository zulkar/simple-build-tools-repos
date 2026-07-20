package com.example.mixed;

import com.google.common.base.Strings;

public class JavaService {
    public String process(String input) {
        if (Strings.isNullOrEmpty(input)) {
            return "";
        }
        return input.toUpperCase();
    }
    
    public int count(String input) {
        return input != null ? input.length() : 0;
    }
}
