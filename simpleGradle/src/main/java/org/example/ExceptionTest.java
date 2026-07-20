package org.example;

/**
 * Exception testing class for exception breakpoint validation
 */
public class ExceptionTest {
    public static void testCheckedException() throws Exception {
        throw new Exception("Checked exception for testing");
    }
    
    public static void testRuntimeException() {
        throw new RuntimeException("Runtime exception for testing");
    }
    
    public static void testIllegalArgumentException(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Value must be positive: " + value);
        }
    }
    
    public static void testNullPointerException() {
        String str = null;
        // Intentionally causing NPE for testing
        @SuppressWarnings("null")
        int length = str.length(); // NPE
        System.out.println("Length: " + length); // Unreachable but prevents unused warning
    }
    
    public static void testArrayIndexOutOfBoundsException() {
        int[] array = new int[5];
        // Intentionally causing ArrayIndexOutOfBoundsException for testing
        int value = array[10]; // ArrayIndexOutOfBoundsException
        System.out.println("Value: " + value); // Unreachable but prevents unused warning
    }
    
    public static void testArithmeticException() {
        // Intentionally causing ArithmeticException for testing
        @SuppressWarnings("unused")
        int result = 10 / 0; // ArithmeticException
    }
    
    public static void testNestedException() {
        try {
            testRuntimeException();
        } catch (RuntimeException e) {
            throw new IllegalStateException("Wrapped exception", e);
        }
    }
    
    public static void testExceptionChain() {
        try {
            testIllegalArgumentException(-1);
        } catch (IllegalArgumentException e) {
            RuntimeException wrapped = new RuntimeException("Chained exception", e);
            throw wrapped;
        }
    }
}

