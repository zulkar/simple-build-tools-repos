package com.example.mixed;

public class MixedAppJava {
    public static void main(String[] args) {
        JavaClient client = new JavaClient();
        
        String formatted = client.format("Hello from Java");
        System.out.println(formatted);
        
        int sum = client.calculate(10, 20);
        System.out.println("Sum: " + sum);
        
        var list = client.createList("item1", "item2", "item3");
        System.out.println("List size: " + list.size());
    }
}
