/**
 * Java Basics — Operators & Expressions
 * 
 * Topics covered:
 * - Arithmetic operators (+, -, *, /, %)
 * - Relational operators (<, >, <=, >=, ==, !=)
 * - Logical operators (&&, ||, !)
 * - Unary operators (++, --, +, -)
 * - Assignment operators (=, +=, -=, *=, /=, %=)
 * - Ternary operator (?:)
 */
public class Operators {

    public static void main(String[] args) {
        System.out.println("=== Operators and Expressions ===");

        int a = 10;
        int b = 5;

        // ==========================================
        // 1. ARITHMETIC OPERATORS
        // ==========================================
        System.out.println("\n=== Arithmetic Operators ===");
        System.out.println("Addition (a + b): " + (a + b));
        System.out.println("Subtraction (a - b): " + (a - b));
        System.out.println("Multiplication (a * b): " + (a * b));
        System.out.println("Division (a / b): " + (a / b));
        System.out.println("Modulus (a % b): " + (a % b));

        // ==========================================
        // 2. RELATIONAL OPERATORS (return boolean)
        // ==========================================
        System.out.println("\n=== Relational Operators ===");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));

        // ==========================================
        // 3. LOGICAL OPERATORS
        // ==========================================
        System.out.println("\n=== Logical Operators ===");
        boolean x = true;
        boolean y = false;
        System.out.println("x && y: " + (x && y)); // AND (true only if both are true)
        System.out.println("x || y: " + (x || y)); // OR (true if at least one is true)
        System.out.println("!x: " + (!x)); // NOT (inverts the value)

        // ⚠️ Interview: Short-circuit evaluation
        // && stops if first is false → second expression is NEVER evaluated
        // || stops if first is true → second expression is NEVER evaluated
        int val = 0;
        if (false && (++val > 0)) {
        } // ++val never runs because left side is already false!
        System.out.println("Short-circuit: val = " + val); // 0 ← second expression never evaluated!

        // ==========================================
        // 4. UNARY OPERATORS
        // ==========================================
        System.out.println("\n=== Unary Operators ===");
        int c = 10;
        System.out.println("Initial c: " + c);
        System.out.println("Post-increment (c++): " + (c++)); // Prints 10, then c becomes 11
        System.out.println("After post-increment, c: " + c);
        System.out.println("Pre-increment (++c): " + (++c)); // c becomes 12, then prints 12

        System.out.println("Post-decrement (c--): " + (c--)); // Prints 12, then c becomes 11
        System.out.println("After post-decrement, c: " + c);
        System.out.println("Pre-decrement (--c): " + (--c)); // c becomes 10, then prints 10

        // ==========================================
        // 5. ASSIGNMENT OPERATORS
        // ==========================================
        System.out.println("\n=== Assignment Operators ===");
        int d = 20;
        System.out.println("Initial d: " + d);
        d += 5; // d = d + 5
        System.out.println("d after += 5: " + d);
        d -= 3; // d = d - 3
        System.out.println("d after -= 3: " + d);
        d *= 2; // d = d * 2
        System.out.println("d after *= 2: " + d);
        d /= 4; // d = d / 4
        System.out.println("d after /= 4: " + d);
        d %= 3; // d = d % 3
        System.out.println("d after %= 3: " + d);

        // ==========================================
        // 6. TERNARY OPERATOR
        // ==========================================
        System.out.println("\n=== Ternary Operator ===");
        // variable = (condition) ? expressionTrue : expressionFalse;
        int max = (a > b) ? a : b;
        System.out.println("Max of " + a + " and " + b + " is: " + max);

        // ==========================================================
        // ⚠️ INTERVIEW TRICKY CONCEPTS BELOW
        // ==========================================================

        // ==========================================
        // 7. INTEGER DIVISION TRAP
        // ==========================================
        System.out.println("\n=== ⚠️ Integer Division Trap ===");
        // int / int = int (truncates decimal, does NOT round!)
        System.out.println("10 / 3   = " + (10 / 3)); // 3 (not 3.33!)
        System.out.println("10 / 4   = " + (10 / 4)); // 2 (not 2.5!)
        System.out.println("-7 / 2   = " + (-7 / 2)); // -3 (truncates toward zero)

        // Fix: cast one operand to double
        System.out.println("10.0 / 3 = " + (10.0 / 3)); // 3.333...
        System.out.println("(double)10 / 3 = " + ((double) 10 / 3)); // 3.333...

        // ==========================================
        // 8. DIVISION BY ZERO — int vs double
        // ==========================================
        System.out.println("\n=== ⚠️ Division by Zero ===");
        // int / 0 → ArithmeticException (crash!)
        // double / 0 → Infinity (no crash!)
        System.out.println("10.0 / 0  = " + (10.0 / 0)); // Infinity
        System.out.println("-10.0 / 0 = " + (-10.0 / 0)); // -Infinity
        System.out.println("0.0 / 0   = " + (0.0 / 0)); // NaN (Not a Number)
        // System.out.println(10 / 0); // ❌ ArithmeticException! Uncomment to test.

        // ==========================================
        // 9. TYPE PROMOTION IN EXPRESSIONS
        // ==========================================
        System.out.println("\n=== ⚠️ Type Promotion ===");
        // Rule: byte, short, char are ALWAYS promoted to int in expressions
        // Why? JVM has NO arithmetic instructions for byte/short/char
        // It only has: iadd (int), ladd (long), fadd (float), dadd (double)
        byte b1 = 10;
        byte b2 = 20;
        // byte b3 = b1 + b2; // ❌ Compile error! Result is int, not byte
        int result = b1 + b2; // ✅ Must use int
        byte b3 = (byte) (b1 + b2); // ✅ Or explicit cast
        System.out.println("byte + byte = int: " + result);

        // Promotion hierarchy:
        // If any operand is double → result is double
        // If any operand is float → result is float
        // If any operand is long → result is long
        // Otherwise → result is int (the minimum arithmetic type)
        System.out.println("5 + 2.0 = " + (5 + 2.0)); // 7.0 (double)
        System.out.println("5 + 2L  = " + (5 + 2L)); // 7 (long)

        // ⚠️ INTEGER OVERFLOW — silent wrap-around!
        // int + int = int (even if result exceeds int range!)
        // Java does NOT throw exception, does NOT promote to long
        System.out.println("\n--- Integer Overflow ---");
        int maxVal = Integer.MAX_VALUE; // 2,147,483,647
        System.out.println("MAX_VALUE     = " + maxVal);
        System.out.println("MAX_VALUE + 1 = " + (maxVal + 1)); // -2147483648 (wraps to MIN!)
        System.out.println("MAX_VALUE + 2 = " + (maxVal + 2)); // -2147483647

        // Byte overflow example
        System.out.println("(byte) 128   = " + ((byte) 128)); // -128 (wraps!)
        System.out.println("(byte) 255   = " + ((byte) 255)); // -1

        // ✅ Safe way: Math.addExact() throws ArithmeticException on overflow
        try {
            int safe = Math.addExact(Integer.MAX_VALUE, 1);
        } catch (ArithmeticException e) {
            System.out.println("Math.addExact caught overflow: " + e.getMessage());
        }

        // ✅ Or use long to avoid overflow
        long safeLong = (long) maxVal + 1;
        System.out.println("Using long: " + safeLong); // 2147483648 ✅

        // ==========================================
        // 10. STRING CONCATENATION TRAPS with +
        // ==========================================
        System.out.println("\n=== ⚠️ String + Operator Traps ===");
        // + is left-to-right; once a String appears, everything after is concatenation
        System.out.println(1 + 2 + "3"); // "33" → (1+2=3) then "3"+"3"
        System.out.println("1" + 2 + 3); // "123" → "1"+"2"="12", "12"+"3"="123"
        System.out.println("1" + (2 + 3)); // "15" → (2+3=5), "1"+"5"="15"
        System.out.println(1 + 2 + "3" + 4 + 5); // "3345" → (1+2=3),"33","334","3345"

        // Trick: what does this print?
        System.out.println("Result: " + 10 + 20); // "Result: 1020" (not 30!)
        System.out.println("Result: " + (10 + 20)); // "Result: 30" (parentheses force addition first)

        // ==========================================
        // 11. == vs .equals() — Objects
        // ==========================================
        System.out.println("\n=== ⚠️ == vs .equals() ===");
        // == compares REFERENCES (memory address)
        // .equals() compares CONTENT (value)

        // String Pool: Java reuses the same object for identical string literals
        // "Hello" literal → Java checks Pool → if exists, reuse; if not, create
        String s1 = "Hello"; // creates "Hello" in String Pool (e.g., address 0x100)
        String s2 = "Hello"; // Pool already has "Hello" → reuses SAME object (0x100)

        // new String(): forces a NEW object on Heap, bypasses Pool
        String s3 = new String("Hello"); // new object on Heap (e.g., address 0x200)

        System.out.println("s1 == s2      : " + (s1 == s2)); // true (both point to 0x100)
        System.out.println("s1 == s3      : " + (s1 == s3)); // false (0x100 != 0x200)
        System.out.println("s1.equals(s3) : " + s1.equals(s3)); // true (same character content)

        // intern() — moves Heap string reference to Pool
        String s4 = s3.intern(); // returns the Pool reference for "Hello"
        System.out.println("s1 == s4      : " + (s1 == s4)); // true (intern returns Pool ref)

        // Why String Pool exists: memory efficiency
        // Without pool: 1000 "Hello" literals = 1000 objects (wasteful)
        // With pool: 1000 "Hello" literals = 1 shared object ✅

        // ⚠️ Rule: ALWAYS use .equals() to compare String content, never ==

        // ==========================================
        // 12. INTEGER CACHING TRAP (-128 to 127)
        // ==========================================
        System.out.println("\n=== ⚠️ Integer Caching (-128 to 127) ===");
        // Java caches Integer objects for values -128 to 127
        Integer i1 = 127;
        Integer i2 = 127;
        System.out.println("127 == 127  : " + (i1 == i2)); // true (cached!)

        Integer i3 = 128;
        Integer i4 = 128;
        System.out.println("128 == 128  : " + (i3 == i4)); // false (not cached, different objects!)
        System.out.println("128 .equals : " + i3.equals(i4)); // true (same value)

        // ⚠️ Rule: ALWAYS use .equals() for wrapper types (Integer, Long, Double, etc.)

        // ==========================================
        // 13. BITWISE OPERATORS
        // ==========================================
        System.out.println("\n=== Bitwise Operators ===");
        int p = 5; // binary: 0101
        int q = 3; // binary: 0011

        System.out.println("5 & 3  (AND)  = " + (p & q)); // 1 (0001)
        System.out.println("5 | 3  (OR)   = " + (p | q)); // 7 (0111)
        System.out.println("5 ^ 3  (XOR)  = " + (p ^ q)); // 6 (0110)
        System.out.println("~5     (NOT)  = " + (~p)); // -6 (inverts all bits)

        // Shift operators
        System.out.println("5 << 1 (left shift)  = " + (p << 1)); // 10 (multiply by 2)
        System.out.println("5 >> 1 (right shift) = " + (p >> 1)); // 2 (divide by 2)

        // --- Negative numbers in binary (Two's Complement) ---
        // Java uses Two's Complement: leftmost bit = sign bit (0=positive, 1=negative)
        // To get negative: flip all bits + add 1
        //
        //   +4  =  00000000 00000000 00000000 00000100
        //   flip → 11111111 11111111 11111111 11111011
        //   +1   → 11111111 11111111 11111111 11111100  = -4
        //
        // ⚠️ Don't just look at last 4 bits! 1100 alone = 12, but
        //    as a full 32-bit signed int, 1111...1100 = -4

        System.out.println("\n--- Negative Numbers in Binary ---");
        System.out.println(" 4 in binary: " + Integer.toBinaryString(4));    // 100
        System.out.println("-4 in binary: " + Integer.toBinaryString(-4));   // 11111111...11111100
        System.out.println(" 8 in binary: " + Integer.toBinaryString(8));    // 1000
        System.out.println("-8 in binary: " + Integer.toBinaryString(-8));   // 11111111...11111000

        // Signed right shift preserves sign bit
        System.out.println("-8 >> 1 = " + (-8 >> 1));    // -4 (fills with 1, stays negative)
        // Unsigned right shift fills with 0
        System.out.println("-8 >>> 1 = " + (-8 >>> 1));  // 2147483644 (fills with 0, becomes positive!)

        // ~n = -(n+1) — quick formula for NOT
        System.out.println("~5 = " + (~5));    // -6  →  -(5+1)
        System.out.println("~0 = " + (~0));    // -1  →  -(0+1)
        System.out.println("~(-1) = " + (~-1)); // 0  →  -(-1+1)

        // ⚠️ Interview trick: Swap two numbers without temp variable using XOR
        int m = 10, n = 20;
        m = m ^ n; // m = 30
        n = m ^ n; // n = 10 (original m)
        m = m ^ n; // m = 20 (original n)
        System.out.println("After XOR swap: m = " + m + ", n = " + n);

        // ⚠️ Interview trick: Check if number is even/odd using &
        int num = 7;
        System.out.println(num + " is " + ((num & 1) == 0 ? "even" : "odd"));

        // ==========================================
        // 14. INSTANCEOF OPERATOR
        // ==========================================
        System.out.println("\n=== instanceof Operator ===");
        String str = "Hello";
        Object obj = "World";

        System.out.println("str instanceof String: " + (str instanceof String)); // true
        System.out.println("obj instanceof String: " + (obj instanceof String)); // true
        System.out.println("null instanceof String: " + (null instanceof String)); // false (always!)

        // Pattern matching instanceof (Java 16+) — avoids explicit cast
        if (obj instanceof String s) {
            System.out.println("Pattern match: " + s.toUpperCase()); // no cast needed!
        }

        // ==========================================
        // 15. OPERATOR PRECEDENCE TRAPS
        // ==========================================
        System.out.println("\n=== ⚠️ Operator Precedence ===");
        // Precedence (high to low): !, *, /, %, +, -, <, >, ==, !=, &&, ||, ?:, =
        int r = 2 + 3 * 4;
        System.out.println("2 + 3 * 4 = " + r); // 14 (not 20! * before +)

        boolean test = true || false && false;
        System.out.println("true || false && false = " + test); // true (&& before ||)
        // Evaluated as: true || (false && false) → true || false → true

        // ⚠️ Tricky: = vs ==
        // if (x = 5) ← ASSIGNMENT, not comparison! Won't compile with int.
        // if (x == 5) ← COMPARISON ✅

        /*
         * ==========================================
         * INTERVIEW CHEAT SHEET — OPERATOR GOTCHAS
         * ==========================================
         * 
         * 1. int / int = int (truncates, doesn't round)
         * 2. int / 0 → ArithmeticException; double / 0 → Infinity
         * 3. byte + byte = int (type promotion)
         * 4. "1" + 2 + 3 = "123" (left-to-right string concatenation)
         * 5. == compares references; .equals() compares values
         * 6. Integer cache: -128 to 127 → == works; beyond that → use .equals()
         * 7. && is short-circuit; & evaluates both sides
         * 8. * / % have higher precedence than + -
         * 9. && has higher precedence than ||
         * 10. XOR swap: a^=b; b^=a; a^=b;
         * 11. Even/odd check: (n & 1) == 0 means even
         * 12. null instanceof anything = false
         */
    }
}
