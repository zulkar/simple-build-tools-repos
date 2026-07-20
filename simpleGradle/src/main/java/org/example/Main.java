package org.example;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Comprehensive test application for LSP DAP validation
 * This application is designed to test various debugging scenarios:
 * - Breakpoints (line, conditional, hit count)
 * - Stepping (next, stepIn, stepOut)
 * - Variables (primitives, objects, arrays, collections)
 * - Stack traces (nested method calls)
 * - Threads (multiple threads)
 * - Exceptions
 */
public class Main {
    private static volatile boolean running = true;
    private static final AtomicInteger globalCounter = new AtomicInteger(0);
    
    // Various variable types for testing (intentionally kept for variable inspection)
    @SuppressWarnings("unused")
    private static int staticInt = 42;
    @SuppressWarnings("unused")
    private static String staticString = "Static String";
    private static List<String> staticList = new ArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("=== LSP DAP Test Application ===");
        System.out.println("Application is running. Attach debugger to test various scenarios.");
        System.out.println("Type 'exit' to stop the application.");
        
        // Initialize static data
        staticList.add("Item 1");
        staticList.add("Item 2");
        staticList.add("Item 3");
        
        // Start input handler thread
        Thread inputThread = new Thread(() -> {
            Scanner scanner = new Scanner(System.in);
            while (running) {
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine().trim().toLowerCase();
                    if (input.equals("exit") || input.equals("quit")) {
                        running = false;
                        System.out.println("Stopping application...");
                        break;
                    }
                }
            }
            scanner.close();
        });
        inputThread.setDaemon(true);
        inputThread.setName("InputHandler");
        // inputThread.start();

        // Start worker threads for multi-threaded testing
        Thread worker1 = new Thread(() -> workerThread("Worker-1", 1));
        Thread worker2 = new Thread(() -> workerThread("Worker-2", 2));
        worker1.setName("Worker-1");
        worker2.setName("Worker-2");
        // worker1.start();
        // worker2.start();
        
        // Main processing loop with various test scenarios
        int iteration = 0;
        while (running) {
            iteration++;
            System.out.println("\n--- Main Loop Iteration #" + iteration + " ---");
            
            // Test scenario 1: Simple method calls for stepping
            testSimpleMethods(iteration);
            
            // Test scenario 2: Nested method calls for stack trace
            testNestedCalls(iteration);
            
            // Test scenario 3: Variable inspection
            testVariables(iteration);
            
            // Test scenario 4: Collections and arrays
            testCollections(iteration);
            
            // Test scenario 5: Conditional logic
            testConditionals(iteration);
            
            // Test scenario 6: Loops
            testLoops(iteration);

            // Test scenario 8: Object creation and manipulation
            testObjects(iteration);
            
            // Test scenario 7: Exception handling
            testExceptions(iteration);

            // Test scenario 9: Calculator methods for evaluation testing
            testCalculator(iteration);
            
            // Test scenario 10: Complex data structures
            testDataStructures(iteration);
            
            // Sleep to allow time for debugging
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        System.out.println("\n=== Application stopped ===");
    }
    
    // Test Case 7.2: Calculator methods for expression evaluation
    private static void testCalculator(int iteration) {
        int a = iteration;
        int b = iteration + 10;
        
        int sum = Calculator.add(a, b);
        int diff = Calculator.subtract(b, a);
        int product = Calculator.multiply(a, 2);
        
        try {
            double quotient = Calculator.divide(b * 1.0, a * 1.0);
            System.out.println("Calculator test - sum: " + sum + ", diff: " + diff + 
                              ", product: " + product + ", quotient: " + quotient);
        } catch (ArithmeticException e) {
            System.out.println("Calculator division error: " + e.getMessage());
        }
        
        if (iteration < 10) {
            int fact = Calculator.factorial(iteration);
            System.out.println("Factorial of " + iteration + " = " + fact);
        }
        
        String expression = iteration + "+" + (iteration + 1);
        String result = Calculator.evaluateExpression(expression);
        System.out.println("Expression evaluation: " + expression + " = " + result);
    }
    
    // Test Case 7.1: Complex data structures for variable inspection
    private static void testDataStructures(int iteration) {
        // Linked list
        DataStructures.Node list = DataStructures.createLinkedList(5);
        
        // Tree structure
        DataStructures.Node tree = DataStructures.createTree(3);
        
        // Complex map
        Map<String, Object> complexMap = DataStructures.createComplexMap();
        
        // 2D array
        int[][] matrix = DataStructures.create2DArray(3, 4);
        
        // Nested collections
        List<Map<String, List<Integer>>> nested = DataStructures.createNestedCollection();
        
        System.out.println("Data structures test - list value: " + list.value + 
                          ", tree value: " + (tree != null ? tree.value : "null") +
                          ", map size: " + complexMap.size() + 
                          ", matrix rows: " + matrix.length +
                          ", nested size: " + nested.size());
    }
    
    // Test Case 4.1, 4.2, 4.3: Stepping scenarios
    private static void testSimpleMethods(int iteration) {
        System.out.println("testSimpleMethods called with iteration: " + iteration);
        int localVar = iteration * 10;
        String result = processValue(localVar);
        System.out.println("Processed result: " + result);
    }
    
    private static String processValue(int value) {
        int doubled = value * 2;
        String formatted = formatNumber(doubled);
        return formatted;
    }
    
    private static String formatNumber(int num) {
        return "Formatted: " + num;
    }
    
    // Test Case 6.2: Stack trace with nested calls
    private static void testNestedCalls(int iteration) {
        System.out.println("testNestedCalls - Level 1");
        int depth = 3;
        nestedCallLevel1(iteration, depth);
    }
    
    private static void nestedCallLevel1(int value, int depth) {
        System.out.println("nestedCallLevel1 - Level 2, depth: " + depth);
        if (depth > 0) {
            nestedCallLevel2(value, depth - 1);
        }
    }
    
    private static void nestedCallLevel2(int value, int depth) {
        System.out.println("nestedCallLevel2 - Level 3, depth: " + depth);
        if (depth > 0) {
            nestedCallLevel3(value, depth - 1);
        }
    }
    
    private static void nestedCallLevel3(int value, int depth) {
        System.out.println("nestedCallLevel3 - Level 4, depth: " + depth);
        int finalValue = value + depth;
        System.out.println("Final nested value: " + finalValue);
    }
    
    // Test Case 7.1: Variables of different types
    private static void testVariables(int iteration) {
        // Primitives
        byte byteVar = (byte) iteration;
        short shortVar = (short) (iteration * 100);
        int intVar = iteration * 1000;
        long longVar = iteration * 10000L;
        float floatVar = iteration * 1.5f;
        double doubleVar = iteration * 2.5;
        char charVar = (char) ('A' + (iteration % 26));
        boolean boolVar = iteration % 2 == 0;
        
        // Objects
        String stringVar = "String value " + iteration;
        Integer integerObj = Integer.valueOf(intVar);
        Double doubleObj = Double.valueOf(doubleVar);
        
        // Use doubleObj to avoid warning
        double doubleValue = doubleObj.doubleValue();
        
        // Arrays
        int[] intArray = {1, 2, 3, 4, 5};
        String[] stringArray = {"one", "two", "three"};
        Object[] objectArray = {intVar, stringVar, integerObj};
        
        // Local variables for inspection
        int localSum = intVar + shortVar;
        String combined = stringVar + " combined with " + integerObj;
        
        // Use variables to avoid warnings (but they're primarily for inspection)
        System.out.println("Variables test - intVar: " + intVar + ", stringVar: " + stringVar + 
                          ", localSum: " + localSum + ", combined: " + combined);
        System.out.println("More vars - byte: " + byteVar + ", long: " + longVar + 
                          ", float: " + floatVar + ", char: " + charVar + ", bool: " + boolVar +
                          ", doubleObj: " + doubleValue);
        System.out.println("Arrays - intArray length: " + intArray.length + 
                          ", stringArray length: " + stringArray.length + 
                          ", objectArray length: " + objectArray.length);
    }
    
    // Test Case 7.1: Collections for variable inspection
    private static void testCollections(int iteration) {
        // List
        List<Integer> integerList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            integerList.add(iteration + i);
        }
        
        // Set
        Set<String> stringSet = new HashSet<>();
        stringSet.add("value1");
        stringSet.add("value2");
        stringSet.add("value3");
        
        // Map
        Map<String, Integer> stringIntMap = new HashMap<>();
        stringIntMap.put("key1", 100);
        stringIntMap.put("key2", 200);
        stringIntMap.put("key3", 300);
        
        // Nested collections
        List<Map<String, List<Integer>>> nestedCollection = new ArrayList<>();
        Map<String, List<Integer>> innerMap = new HashMap<>();
        innerMap.put("list1", Arrays.asList(1, 2, 3));
        innerMap.put("list2", Arrays.asList(4, 5, 6));
        nestedCollection.add(innerMap);
        
        System.out.println("Collections test - list size: " + integerList.size() + 
                          ", map size: " + stringIntMap.size());
    }
    
    // Test Case 3.1, 3.2: Conditional logic for breakpoints
    private static void testConditionals(int iteration) {
        if (iteration % 2 == 0) {
            System.out.println("Even iteration");
            handleEvenCase(iteration);
        } else {
            System.out.println("Odd iteration");
            handleOddCase(iteration);
        }
        
        if (iteration > 10) {
            System.out.println("Iteration > 10");
        } else if (iteration > 5) {
            System.out.println("Iteration > 5");
        } else {
            System.out.println("Iteration <= 5");
        }
        
        switch (iteration % 4) {
            case 0:
                System.out.println("Case 0");
                break;
            case 1:
                System.out.println("Case 1");
                break;
            case 2:
                System.out.println("Case 2");
                break;
            default:
                System.out.println("Default case");
        }
    }
    
    private static void handleEvenCase(int value) {
        int result = value / 2;
        System.out.println("Even case result: " + result);
    }
    
    private static void handleOddCase(int value) {
        int result = value * 2;
        System.out.println("Odd case result: " + result);
    }
    
    // Test Case 5.1: Loops for breakpoint testing
    private static void testLoops(int iteration) {
        // For loop
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += i;
            System.out.println("For loop iteration " + i + ", sum: " + sum);
        }
        
        // While loop
        int count = 0;
        while (count < 3) {
            count++;
            System.out.println("While loop count: " + count);
        }
        
        // Enhanced for loop
        List<String> items = Arrays.asList("apple", "banana", "cherry");
        for (String item : items) {
            System.out.println("Item: " + item);
        }
        
        // Nested loops
        int totalProduct = 0;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                int product = i * j;
                totalProduct += product;
                System.out.println("Nested loop: i=" + i + ", j=" + j + ", product=" + product);
            }
        }
        System.out.println("Total product: " + totalProduct);
    }
    
    // Test Case: Exception handling
    private static void testExceptions(int iteration) {

        // test actual unhandled exception
        ExceptionTest.testExceptionChain();

        try {
            if (iteration % 3 == 0) {
                throwExceptionMethod(iteration);
            } else {
                safeMethod(iteration);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e.getMessage());
            handleException(e);
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }
    
    private static void throwExceptionMethod(int value) {
        if (value > 0) {
            throw new IllegalArgumentException("Test exception for value: " + value);
        }
    }
    
    private static void safeMethod(int value) {
        System.out.println("Safe method executed with value: " + value);
    }
    
    private static void handleException(Exception e) {
        System.out.println("Exception handler: " + e.getClass().getSimpleName());
        StackTraceElement[] stack = e.getStackTrace();
        System.out.println("Stack trace length: " + stack.length);
    }
    
    // Test Case 7.1: Object creation and manipulation
    private static void testObjects(int iteration) {
        // Create test objects
        TestClass obj1 = new TestClass("Object1", iteration);
        TestClass obj2 = new TestClass("Object2", iteration * 2);
        
        // Call methods on objects
        String result1 = obj1.processData();
        int result2 = obj2.calculateValue();
        
        // Object with nested objects
        TestClass parent = new TestClass("Parent", iteration);
        TestClass child = new TestClass("Child", iteration + 1);
        parent.setChild(child);
        
        System.out.println("Objects test - result1: " + result1 + ", result2: " + result2);
    }
    
    // Test Case 6.1: Worker thread for multi-threaded testing
    private static void workerThread(String name, int multiplier) {
        int localCounter = 0;
        while (running) {
            localCounter++;
            int value = localCounter * multiplier;
            globalCounter.incrementAndGet();
            
            // Nested call in thread
            processInThread(name, value);
            
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("Worker thread " + name + " stopped");
    }
    
    private static void processInThread(String threadName, int value) {
        System.out.println("Thread " + threadName + " processing value: " + value);
        int processed = value * 2;
        System.out.println("Thread " + threadName + " processed result: " + processed);
    }
}
