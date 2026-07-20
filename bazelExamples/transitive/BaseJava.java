package com.example.transitive;

import com.google.common.collect.Lists;
import java.util.List;

public class BaseJava {
    public static List<String> createBaseList(String... items) {
        return Lists.newArrayList(items);
    }
}
