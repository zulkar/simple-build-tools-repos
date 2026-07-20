package org.example;

import java.util.*;

/**
 * Data structures class for testing variable inspection
 */
public class DataStructures {
    
    public static class Node {
        public int value;
        public Node next;
        public Node prev;
        public List<Node> children;
        
        public Node(int value) {
            this.value = value;
            this.children = new ArrayList<>();
        }
        
        public void addChild(Node child) {
            children.add(child);
        }
    }
    
    public static Node createLinkedList(int size) {
        Node head = new Node(0);
        Node current = head;
        for (int i = 1; i < size; i++) {
            Node next = new Node(i);
            current.next = next;
            next.prev = current;
            current = next;
        }
        return head;
    }
    
    public static Node createTree(int depth) {
        if (depth <= 0) {
            return null;
        }
        Node root = new Node(depth);
        if (depth > 1) {
            root.addChild(createTree(depth - 1));
            root.addChild(createTree(depth - 1));
        }
        return root;
    }
    
    public static Map<String, Object> createComplexMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("string", "value");
        map.put("integer", 42);
        map.put("double", 3.14);
        map.put("boolean", true);
        map.put("list", Arrays.asList(1, 2, 3, 4, 5));
        map.put("nestedMap", createNestedMap());
        return map;
    }
    
    private static Map<String, Object> createNestedMap() {
        Map<String, Object> nested = new HashMap<>();
        nested.put("level", 2);
        nested.put("items", Arrays.asList("a", "b", "c"));
        return nested;
    }
    
    public static int[][] create2DArray(int rows, int cols) {
        int[][] array = new int[rows][cols];
        int value = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array[i][j] = value++;
            }
        }
        return array;
    }
    
    public static List<Map<String, List<Integer>>> createNestedCollection() {
        List<Map<String, List<Integer>>> result = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Map<String, List<Integer>> map = new HashMap<>();
            List<Integer> list = new ArrayList<>();
            for (int j = 0; j < 5; j++) {
                list.add(i * 10 + j);
            }
            map.put("key" + i, list);
            result.add(map);
        }
        return result;
    }
}

