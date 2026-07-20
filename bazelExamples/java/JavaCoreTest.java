package com.example.java;

import org.junit.Test;
import static org.junit.Assert.*;

public class JavaCoreTest {
    @Test
    public void testProcess() {
        JavaCore core = new JavaCore(JavaUtils.createList("test1", "test2"));
        String result = core.process();
        assertEquals("test1, test2", result);
    }
    
    @Test
    public void testSize() {
        JavaCore core = new JavaCore(JavaUtils.createList("a", "b", "c", "d"));
        assertEquals(4, core.size());
    }
}
