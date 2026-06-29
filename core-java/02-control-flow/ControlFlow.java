/**
 * Control Flow — if/else, switch, loops
 * 
 * Topics covered:
 * - if / else if / else
 * - switch (traditional & enhanced switch expressions Java 14+)
 * - for loop, enhanced for-each loop
 * - while & do-while loops
 * - break, continue, labeled loops
 */
public class ControlFlow {

    public static void main(String[] args) {

        // ==========================================
        // 1. IF / ELSE IF / ELSE
        // ==========================================
        System.out.println("=== if / else ===");
        int score = 85;

        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }

        // ==========================================
        // 2. SWITCH — Traditional
        // ==========================================
        System.out.println("\n=== switch (Traditional) ===");
        String day = "MONDAY";

        switch (day) {
            case "MONDAY":
            case "TUESDAY":
            case "WEDNESDAY":
            case "THURSDAY":
            case "FRIDAY":
                System.out.println(day + " → Weekday");
                break;
            case "SATURDAY":
            case "SUNDAY":
                System.out.println(day + " → Weekend");
                break;
            default:
                System.out.println("Invalid day");
        }

        // ==========================================
        // 3. SWITCH EXPRESSIONS (Java 14+)
        // ==========================================
        System.out.println("\n=== switch Expression (Java 14+) ===");

        String type = switch (day) {
            case "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY" -> "Weekday";
            case "SATURDAY", "SUNDAY" -> "Weekend";
            default -> "Invalid";
        };
        System.out.println(day + " → " + type);

        // yield keyword for multi-line blocks
        int numLetters = switch (day) {
            case "MONDAY", "FRIDAY", "SUNDAY" -> 6;
            case "TUESDAY" -> 7;
            case "WEDNESDAY" -> 9;
            case "THURSDAY", "SATURDAY" -> 8;
            default -> {
                System.out.println("Unknown day");
                yield -1;
            }
        };
        System.out.println(day + " has " + numLetters + " letters");

        // ==========================================
        // 4. FOR LOOP
        // ==========================================
        System.out.println("\n=== for loop ===");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Enhanced for-each loop
        System.out.println("\n=== for-each loop ===");
        String[] fruits = {"Apple", "Banana", "Cherry"};
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }

        // ==========================================
        // 5. WHILE & DO-WHILE
        // ==========================================
        System.out.println("\n=== while loop ===");
        int count = 3;
        while (count > 0) {
            System.out.println("Count: " + count);
            count--;
        }

        System.out.println("\n=== do-while loop ===");
        int num = 0;
        do {
            System.out.println("Executes at least once! num = " + num);
            num++;
        } while (num < 0);  // condition is false, but body ran once

        // ==========================================
        // 6. BREAK & CONTINUE
        // ==========================================
        System.out.println("\n=== break & continue ===");

        // break — exits the loop entirely
        for (int i = 1; i <= 10; i++) {
            if (i == 5) break;
            System.out.print(i + " ");  // 1 2 3 4
        }
        System.out.println(" ← break at 5");

        // continue — skips current iteration
        for (int i = 1; i <= 5; i++) {
            if (i == 3) continue;
            System.out.print(i + " ");  // 1 2 4 5
        }
        System.out.println(" ← continue at 3");

        // ==========================================
        // 7. LABELED LOOPS (Interview question!)
        // ==========================================
        System.out.println("\n=== Labeled break ===");
        outer:
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == 1 && j == 1) {
                    System.out.println("Breaking outer at i=" + i + ", j=" + j);
                    break outer;  // breaks out of BOTH loops
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }
}
