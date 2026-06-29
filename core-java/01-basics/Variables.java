/**
 * Java Basics — Variables, Data Types & Wrapper Classes
 * 
 * Topics covered:
 * - Primitive data types (byte, short, int, long, float, double, char, boolean)
 * - Reference types (String, Arrays, Objects)
 * - Type casting (widening & narrowing)
 * - Variable scopes (local, instance, static)
 * - Constants (final keyword)
 * - Wrapper classes (Integer, Double, Character, Boolean, etc.)
 * - Autoboxing & Unboxing
 * - Integer Caching (-128 to 127)
 * - Parsing & conversion methods
 * - Interview traps: NullPointerException, == vs .equals(), performance
 */
public class Variables {

    // Instance variable — belongs to the object
    String name = "John";

    // Static variable — belongs to the class
    static int count = 0;

    // Constant — cannot be changed
    static final double PI = 3.14159;

    public static void main(String[] args) {

        // ==========================================
        // 1. PRIMITIVE DATA TYPES (8 types)
        // ==========================================
        byte myByte = 127;               // 1 byte  | -128 to 127
        short myShort = 32000;            // 2 bytes | -32,768 to 32,767
        int myInt = 100000;               // 4 bytes | ~-2.1B to ~2.1B
        long myLong = 100000L;            // 8 bytes | very large range
        float myFloat = 5.75f;            // 4 bytes | ~6-7 decimal digits
        double myDouble = 19.99;          // 8 bytes | ~15-16 decimal digits
        char myChar = 'A';               // 2 bytes | single character (Unicode)
        boolean myBool = true;            // 1 bit   | true or false

        System.out.println("=== Primitive Data Types ===");
        System.out.println("byte: " + myByte);
        System.out.println("short: " + myShort);
        System.out.println("int: " + myInt);
        System.out.println("long: " + myLong);
        System.out.println("float: " + myFloat);
        System.out.println("double: " + myDouble);
        System.out.println("char: " + myChar);
        System.out.println("boolean: " + myBool);

        // ==========================================
        // 1b. ⚠️ FLOAT/DOUBLE PRECISION — Why they can't be exact
        // ==========================================
        System.out.println("\n=== ⚠️ Float/Double Precision ===");

        // int and float are both 4 bytes (32 bits) — but they use bits differently:
        // int:   [1 sign][31 bits for exact value]         → exact whole numbers
        // float: [1 sign][8 exponent][23 mantissa/fraction] → approximate decimals
        //
        // float uses scientific notation in binary:
        //   value = (-1)^sign × 1.mantissa × 2^(exponent-127)
        //   23 mantissa bits ≈ 6-7 decimal digits of precision
        //   8 exponent bits  → huge range (±3.4 × 10^38)
        //
        // Trade-off: float has HUGE range but LOSES precision!

        // ⚠️ PRECISION LOSS DEMO
        System.out.println("0.1f + 0.2f = " + (0.1f + 0.2f));             // 0.3 (looks ok)
        System.out.println("0.1f + 0.2f == 0.3f? " + (0.1f + 0.2f == 0.3f)); // false! 😱

        System.out.println("0.1 + 0.2   = " + (0.1 + 0.2));               // 0.30000000000000004
        System.out.println("0.1 + 0.2 == 0.3? " + (0.1 + 0.2 == 0.3));    // false!

        // Why? 0.1 in binary is like 1/3 in decimal — it NEVER ends:
        // 0.1 (decimal) = 0.000110011001100110011... (binary, repeating forever!)
        // So float/double store an APPROXIMATION, not the exact value.

        // ⚠️ Large float loses small additions
        float bigFloat = 100_000_000f;        // 100 million
        System.out.println("100M + 1 = " + (bigFloat + 1));  // 1.0E8 (lost the +1!)
        // Why? float only has ~7 digits of precision, 100000001 needs 9 digits

        // double is better (15-16 digits) but still not exact
        // double: [1 sign][11 exponent][52 mantissa] = 64 bits

        // ==========================================
        // 1c. ✅ BigDecimal — Exact decimal arithmetic
        // ==========================================
        System.out.println("\n=== ✅ BigDecimal — Exact Arithmetic ===");

        // ⚠️ NEVER use float/double for money! Use BigDecimal.
        java.math.BigDecimal bd1 = new java.math.BigDecimal("0.1");
        java.math.BigDecimal bd2 = new java.math.BigDecimal("0.2");
        java.math.BigDecimal bdSum = bd1.add(bd2);
        System.out.println("BigDecimal: 0.1 + 0.2 = " + bdSum);           // 0.3 ✅ exact!
        System.out.println("Equals 0.3? " + bdSum.equals(new java.math.BigDecimal("0.3"))); // true

        // ⚠️ TRAP: Don't use new BigDecimal(0.1) — it captures the imprecise double!
        java.math.BigDecimal bad = new java.math.BigDecimal(0.1);    // BAD
        java.math.BigDecimal good = new java.math.BigDecimal("0.1"); // GOOD
        System.out.println("new BigDecimal(0.1)   = " + bad);    // 0.100000000000000005...
        System.out.println("new BigDecimal(\"0.1\") = " + good);  // 0.1 ✅

        // BigDecimal arithmetic (immutable — returns new object)
        java.math.BigDecimal price2 = new java.math.BigDecimal("19.99");
        java.math.BigDecimal tax = new java.math.BigDecimal("0.08");
        java.math.BigDecimal taxAmount = price2.multiply(tax);
        java.math.BigDecimal total = price2.add(taxAmount);
        System.out.println("Price: $" + price2);
        System.out.println("Tax (8%): $" + taxAmount);
        System.out.println("Total: $" + total);

        // Rounding
        java.math.BigDecimal divided = new java.math.BigDecimal("10")
            .divide(new java.math.BigDecimal("3"), 2, java.math.RoundingMode.HALF_UP);
        System.out.println("10 / 3 (rounded): " + divided);  // 3.33

        // Comparison — ⚠️ use compareTo(), NOT equals()!
        // equals() checks value AND scale: 2.0 ≠ 2.00
        // compareTo() checks value only: 2.0 == 2.00
        java.math.BigDecimal x1 = new java.math.BigDecimal("2.0");
        java.math.BigDecimal x2 = new java.math.BigDecimal("2.00");
        System.out.println("2.0.equals(2.00): " + x1.equals(x2));          // false!
        System.out.println("2.0.compareTo(2.00): " + (x1.compareTo(x2) == 0)); // true ✅

        /*
         * ⚠️ Interview Cheat Sheet — float/double vs BigDecimal:
         * 1. float/double use IEEE 754 — approximate, NOT exact
         * 2. 0.1 + 0.2 ≠ 0.3 in float/double (binary can't represent 0.1 exactly)
         * 3. NEVER use float/double for money → use BigDecimal
         * 4. Always use new BigDecimal("string"), NOT new BigDecimal(double)
         * 5. BigDecimal is immutable — operations return new objects
         * 6. Use compareTo() to compare BigDecimals, NOT equals()
         * 7. float: ~7 digits precision, double: ~15 digits precision
         */


        // 2. TYPE CASTING
        // ==========================================
        System.out.println("\n=== Type Casting ===");

        // Widening (automatic) — smaller to larger type
        int num = 100;
        double widened = num;  // int → double (no data loss)
        System.out.println("Widening: int " + num + " → double " + widened);

        // Narrowing (manual) — larger to smaller type
        double price = 9.99;
        int narrowed = (int) price;  // double → int (loses decimal)
        System.out.println("Narrowing: double " + price + " → int " + narrowed);

        // ==========================================
        // 3. REFERENCE TYPES
        // ==========================================
        System.out.println("\n=== Reference Types ===");

        String greeting = "Hello, Java!";
        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("String: " + greeting);
        System.out.println("Array length: " + numbers.length);

        // ==========================================
        // 4. var (Java 10+) — Type Inference
        // ==========================================
        System.out.println("\n=== var (Type Inference) ===");

        var message = "Type inferred as String";
        var number = 42;        // inferred as int
        var decimal = 3.14;     // inferred as double

        System.out.println(message + " | " + number + " | " + decimal);

        // ==========================================
        // 5. CONSTANTS
        // ==========================================
        System.out.println("\n=== Constants ===");
        System.out.println("PI = " + PI);
        // PI = 3.0;  // ❌ Compile error — final cannot be reassigned

        // ==========================================================
        //  ⚠️ WRAPPER CLASSES — Interview Critical Topics
        // ==========================================================

        // ==========================================
        // 6. PRIMITIVE vs WRAPPER — The Pairs
        // ==========================================
        System.out.println("\n=== Wrapper Classes ===");
        /*
         * Primitive → Wrapper (object version)
         * ┌───────────┬─────────────┬────────────┬─────────────────┐
         * │ Primitive  │  Wrapper    │   Size     │ Default Value   │
         * ├───────────┼─────────────┼────────────┼─────────────────┤
         * │ byte      │  Byte       │  1 byte    │ 0     vs null   │
         * │ short     │  Short      │  2 bytes   │ 0     vs null   │
         * │ int       │  Integer    │  4 bytes   │ 0     vs null   │
         * │ long      │  Long       │  8 bytes   │ 0L    vs null   │
         * │ float     │  Float      │  4 bytes   │ 0.0f  vs null   │
         * │ double    │  Double     │  8 bytes   │ 0.0   vs null   │
         * │ char      │  Character  │  2 bytes   │ '\u0000' vs null│
         * │ boolean   │  Boolean    │  ~1 bit    │ false vs null   │
         * └───────────┴─────────────┴────────────┴─────────────────┘
         * 
         * Key difference: Primitives CANNOT be null, Wrappers CAN be null
         * Key difference: Primitives go on STACK, Wrappers go on HEAP
         */

        // ==========================================
        // 7. AUTOBOXING & UNBOXING (Java 5+)
        // ==========================================
        System.out.println("\n=== Autoboxing & Unboxing ===");

        // Autoboxing: primitive → wrapper (automatic)
        Integer autoBoxed = 42;              // compiler does: Integer.valueOf(42)
        Double autoBoxedD = 3.14;            // compiler does: Double.valueOf(3.14)
        Boolean autoBoxedB = true;           // compiler does: Boolean.valueOf(true)
        Character autoBoxedC = 'A';          // compiler does: Character.valueOf('A')

        System.out.println("Autoboxed Integer: " + autoBoxed);
        System.out.println("Autoboxed Double: " + autoBoxedD);
        System.out.println("Autoboxed Boolean: " + autoBoxedB);
        System.out.println("Autoboxed Character: " + autoBoxedC);

        // Unboxing: wrapper → primitive (automatic)
        int unboxed = autoBoxed;             // compiler does: autoBoxed.intValue()
        double unboxedD = autoBoxedD;        // compiler does: autoBoxedD.doubleValue()
        System.out.println("Unboxed int: " + unboxed);
        System.out.println("Unboxed double: " + unboxedD);

        // ⚠️ What compiler actually does behind the scenes:
        // Integer x = 10;     →  Integer x = Integer.valueOf(10);
        // int y = x;          →  int y = x.intValue();

        // ==========================================
        // 8. ⚠️ NULLPOINTEREXCEPTION TRAP
        // ==========================================
        System.out.println("\n=== ⚠️ NullPointerException Trap ===");
        // Wrappers CAN be null — unboxing null CRASHES!

        Integer nullInt = null;
        try {
            int crash = nullInt;  // ❌ NullPointerException! (unboxing null)
        } catch (NullPointerException e) {
            System.out.println("Caught NPE: unboxing null Integer → " + e);
        }

        // ⚠️ This is common in real code:
        // Map<String, Integer> map = new HashMap<>();
        // int value = map.get("missing_key");  // get() returns null → NPE on unboxing!
        // Fix: use getOrDefault() or check for null first

        // Safe way:
        Integer safeVal = null;
        int result = (safeVal != null) ? safeVal : 0;  // ✅ check first
        System.out.println("Safe unboxing: " + result);

        // ==========================================
        // 9. ⚠️ INTEGER CACHING (-128 to 127)
        // ==========================================
        System.out.println("\n=== ⚠️ Integer Caching ===");
        // Java pre-caches Integer objects for values -128 to 127
        // Integer.valueOf(n) returns SAME object for cached range

        Integer a1 = 127;   // Integer.valueOf(127) → cached object
        Integer a2 = 127;   // Integer.valueOf(127) → SAME cached object
        System.out.println("127 == 127  : " + (a1 == a2));    // true (same object!)

        Integer b1 = 128;   // Integer.valueOf(128) → NEW object (not cached)
        Integer b2 = 128;   // Integer.valueOf(128) → ANOTHER new object
        System.out.println("128 == 128  : " + (b1 == b2));    // false (different objects!)
        System.out.println("128 equals  : " + b1.equals(b2)); // true (same value)

        // Cache ranges for all wrappers:
        // Byte, Short, Integer, Long → -128 to 127
        // Character → 0 to 127
        // Boolean → true & false (always cached)
        // Float, Double → NO cache

        // ⚠️ Rule: ALWAYS use .equals() for wrapper comparisons!

        // ==========================================
        // 10. == vs .equals() for WRAPPERS
        // ==========================================
        System.out.println("\n=== ⚠️ == vs .equals() for Wrappers ===");

        // == on primitives → compares VALUES ✅
        int p1 = 1000, p2 = 1000;
        System.out.println("int == int     : " + (p1 == p2));      // true (value comparison)

        // == on wrappers → compares REFERENCES ❌
        Integer w1 = 1000, w2 = 1000;
        System.out.println("Integer == Integer : " + (w1 == w2));   // false (reference comparison!)
        System.out.println("Integer .equals()  : " + w1.equals(w2)); // true (value comparison)

        // Mixed: primitive == wrapper → unboxes wrapper, compares values
        int prim = 1000;
        Integer wrap = 1000;
        System.out.println("int == Integer : " + (prim == wrap));    // true (wrapper unboxed!)

        // ==========================================
        // 11. USEFUL WRAPPER METHODS
        // ==========================================
        System.out.println("\n=== Wrapper Utility Methods ===");

        // --- Parsing Strings to primitives ---
        int parsed = Integer.parseInt("123");            // String → int
        double parsedD = Double.parseDouble("3.14");     // String → double
        boolean parsedB = Boolean.parseBoolean("true");  // String → boolean
        long parsedL = Long.parseLong("999999999999");   // String → long
        System.out.println("parseInt: " + parsed);
        System.out.println("parseDouble: " + parsedD);
        System.out.println("parseBoolean: " + parsedB);
        System.out.println("parseLong: " + parsedL);

        // ⚠️ Invalid parse throws NumberFormatException
        try {
            int badParse = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("parseInt(\"abc\") → " + e.getMessage());
        }

        // --- valueOf() → returns WRAPPER object ---
        Integer fromStr = Integer.valueOf("42");         // String → Integer
        Integer fromInt = Integer.valueOf(42);           // int → Integer (may use cache)
        System.out.println("valueOf: " + fromStr);

        // parseInt() vs valueOf():
        // parseInt("42")  → returns primitive int
        // valueOf("42")   → returns Integer object (may use cache)

        // --- Converting to different types ---
        Integer num2 = 42;
        System.out.println("intValue: " + num2.intValue());
        System.out.println("doubleValue: " + num2.doubleValue());
        System.out.println("floatValue: " + num2.floatValue());
        System.out.println("longValue: " + num2.longValue());

        // --- String conversion ---
        String str1 = Integer.toString(255);          // int → String
        String str2 = String.valueOf(255);             // int → String (works for all types)
        String hex = Integer.toHexString(255);         // "ff"
        String bin = Integer.toBinaryString(255);      // "11111111"
        String oct = Integer.toOctalString(255);       // "377"
        System.out.println("toString: " + str1);
        System.out.println("toHexString(255): " + hex);
        System.out.println("toBinaryString(255): " + bin);
        System.out.println("toOctalString(255): " + oct);

        // --- Min, Max, Constants ---
        System.out.println("\nInteger.MAX_VALUE: " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("Integer.SIZE: " + Integer.SIZE + " bits");
        System.out.println("Integer.BYTES: " + Integer.BYTES + " bytes");
        System.out.println("Integer.max(10, 20): " + Integer.max(10, 20));
        System.out.println("Integer.min(10, 20): " + Integer.min(10, 20));
        System.out.println("Integer.sum(10, 20): " + Integer.sum(10, 20));

        // --- Compare ---
        System.out.println("Integer.compare(10, 20): " + Integer.compare(10, 20));  // -1 (10 < 20)
        System.out.println("Integer.compare(20, 10): " + Integer.compare(20, 10));  // 1  (20 > 10)
        System.out.println("Integer.compare(10, 10): " + Integer.compare(10, 10));  // 0  (equal)

        // ==========================================
        // 12. ⚠️ PERFORMANCE TRAP — Autoboxing in Loops
        // ==========================================
        System.out.println("\n=== ⚠️ Performance Trap ===");

        // ❌ BAD — Integer autoboxing in every iteration!
        // Creates thousands of Integer objects on heap → GC pressure
        Long badSum = 0L;
        for (int i = 0; i < 1000; i++) {
            badSum += i;  // unbox Long → add → autobox to new Long → repeat!
        }
        System.out.println("Bad sum (Long wrapper): " + badSum);

        // ✅ GOOD — pure primitive, no object creation
        long goodSum = 0L;
        for (int i = 0; i < 1000; i++) {
            goodSum += i;  // fast arithmetic on stack, no objects
        }
        System.out.println("Good sum (long primitive): " + goodSum);

        // ⚠️ In real apps, this difference = significant performance impact!

        // ==========================================
        // 13. WHEN TO USE PRIMITIVE vs WRAPPER
        // ==========================================
        /*
         * USE PRIMITIVE (int, double, etc.) when:
         * ✅ Performance matters (loops, calculations)
         * ✅ Value can never be null
         * ✅ Local variables and method parameters
         * ✅ Array elements (int[] is faster than Integer[])
         *
         * USE WRAPPER (Integer, Double, etc.) when:
         * ✅ Need null to represent "no value" / "not set"
         * ✅ Collections require objects (List<Integer>, Map<String, Integer>)
         * ✅ Generics (you can't use primitives with generics: List<int> ❌)
         * ✅ Need utility methods (parseInt, compare, toBinaryString)
         * ✅ Database columns (NULL values map to wrapper types)
         * ✅ JSON/API responses (fields might be absent → null)
         */

        // ==========================================
        // 14. CHARACTER WRAPPER — Useful Methods
        // ==========================================
        System.out.println("\n=== Character Wrapper ===");
        char ch = '7';
        System.out.println("isDigit('7'): " + Character.isDigit(ch));         // true
        System.out.println("isLetter('7'): " + Character.isLetter(ch));       // false
        System.out.println("isLetterOrDigit('7'): " + Character.isLetterOrDigit(ch)); // true

        char letter = 'a';
        System.out.println("isUpperCase('a'): " + Character.isUpperCase(letter));  // false
        System.out.println("toUpperCase('a'): " + Character.toUpperCase(letter));  // A
        System.out.println("isWhitespace(' '): " + Character.isWhitespace(' '));   // true

        /*
         * ==========================================
         * INTERVIEW CHEAT SHEET — WRAPPER CLASSES
         * ==========================================
         * 
         * 1. Autoboxing = primitive → wrapper (Integer x = 10)
         * 2. Unboxing = wrapper → primitive (int y = x)
         * 3. Unboxing null → NullPointerException!
         * 4. Integer cache: -128 to 127 (== works), beyond: use .equals()
         * 5. parseInt() returns int; valueOf() returns Integer
         * 6. Don't use wrappers in loops (performance killer)
         * 7. Wrappers are IMMUTABLE (like String)
         * 8. == on wrappers compares REFERENCES, not values
         * 9. Mixed == (int == Integer) → unboxes, compares values
         * 10. All wrappers extend Number (except Boolean & Character)
         * 11. Wrappers implement Comparable → natural ordering
         * 12. Use primitives for speed, wrappers for null/collections/generics
         */
    }
}
