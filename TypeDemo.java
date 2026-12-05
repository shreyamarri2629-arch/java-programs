public class TypeDemo {
    public static void main(String[] args) {
        
        // =====================================================================
        // 1. TYPE CONVERSION (Widening / Implicit Casting)
        // =====================================================================
        System.out.println("--- 1. Type Conversion (Widening) ---");
        int intVal = 100;
        // Automatic conversion from int to long
        long longVal = intVal; 
        // Automatic conversion from long to float
        float floatVal = longVal; 
        
        System.out.println("Integer value: " + intVal);
        System.out.println("Automatically converted to Long: " + longVal);
        System.out.println("Automatically converted to Float: " + floatVal);
        System.out.println();


        // =====================================================================
        // 2. TYPE CASTING (Narrowing / Explicit Casting)
        // =====================================================================
        System.out.println("--- 2. Type Casting (Narrowing) ---");
        double doubleVal = 50.45;
        // Explicit casting from double to int (fractional part is lost)
        int castedInt = (int) doubleVal; 
        
        // Explicit casting from int to byte (potential data loss if out of range)
        int largeInt = 130;
        byte castedByte = (byte) largeInt; 
        
        System.out.println("Original Double value: " + doubleVal);
        System.out.println("Explicitly casted to Int (Truncated): " + castedInt);
        System.out.println("Original Int value (130): " + largeInt);
        System.out.println("Explicitly casted to Byte (Overflow wrap): " + castedByte);
        System.out.println();


    // =====================================================================
        // 3. AUTOMATIC TYPE PROMOTION IN EXPRESSIONS
        // =====================================================================
        System.out.println("--- 3. Automatic Type Promotion ---");
        byte b = 42;
        char c = 'a'; // ASCII value of 'a' is 97
        short s = 1024;
        int i = 50000;
        float f = 5.67f;
        double d = .1234;
        
        // Expression: (f * b) + (i / c) - (d * s)
        // Step 1: f * b -> float * byte -> promoted to float
        // Step 2: i / c -> int / char -> promoted to int
        // Step 3: d * s -> double * short -> promoted to double
        // Final evaluated result becomes double
        double result = (f * b) + (i / c) - (d * s);
        
        System.out.println("Result of expression evaluation: " + result);
    }
}