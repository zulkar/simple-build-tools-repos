package com.example.java;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.List;

public class JavaUtilsTest {
    @Test
    public void testCreateList() {
        List<String> list = JavaUtils.createList("a", "b", "c");
        assertEquals(3, list.size());
        assertEquals("a", list.get(0));
    }
    
    @Test
    public void testJoin() {
        List<String> list = JavaUtils.createList("x", "y", "z");
        String result = JavaUtils.join(list);
        assertEquals("x, y, z", result);
    }
}
