package com.example.mixed;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.List;

public class MixedTestJava {
    @Test
    public void testJavaClientWithKotlinHelper() {
        JavaClient client = new JavaClient();
        
        String formatted = client.format("test");
        assertEquals("[test]", formatted);
    }
    
    @Test
    public void testCalculate() {
        JavaClient client = new JavaClient();
        int result = client.calculate(5, 7);
        assertEquals(12, result);
    }
    
    @Test
    public void testCreateList() {
        JavaClient client = new JavaClient();
        List<String> list = client.createList("a", "b", "c");
        assertEquals(3, list.size());
    }
}
