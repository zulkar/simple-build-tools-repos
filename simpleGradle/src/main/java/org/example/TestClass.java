package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Test class for object inspection and method calls
 */
public class TestClass {
    private String name;
    private int value;
    private TestClass child;
    private List<String> items;
    
    public TestClass(String name, int value) {
        this.name = name;
        this.value = value;
        this.items = new ArrayList<>();
        this.items.add("item1");
        this.items.add("item2");
        this.items.add("item3");
    }
    
    public String processData() {
        String result = name + " processed";
        int doubled = doubleValue();
        return result + " with value " + doubled;
    }
    
    public int calculateValue() {
        int sum = value;
        sum = addToValue(sum, 10);
        return multiplyValue(sum, 2);
    }
    
    private int doubleValue() {
        return value * 2;
    }
    
    private int addToValue(int current, int addition) {
        return current + addition;
    }
    
    private int multiplyValue(int current, int multiplier) {
        return current * multiplier;
    }
    
    public void setChild(TestClass child) {
        this.child = child;
    }
    
    public TestClass getChild() {
        return child;
    }
    
    public String getName() {
        return name;
    }
    
    public int getValue() {
        return value;
    }
    
    public List<String> getItems() {
        return items;
    }
    
    @Override
    public String toString() {
        return "TestClass{name='" + name + "', value=" + value + "}";
    }
}

