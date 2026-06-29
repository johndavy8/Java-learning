import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Core Java — Collections Framework (Interview Masterclass)
 * 
 * Topics covered:
 * 1. List Interface (ArrayList vs LinkedList)
 * 2. Set Interface (HashSet, LinkedHashSet, TreeSet)
 * 3. Map Interface (HashMap, LinkedHashMap, TreeMap)
 * 4. Queue & Deque (PriorityQueue, ArrayDeque)
 * 5. Iterators (Fail-Fast vs Fail-Safe)
 * 6. Sorting (Comparable vs Comparator)
 * 7. Collections Utility Methods & Immutability
 * 
 * ⚠️ Interview Deep Dives:
 * - HashMap Internal Working (Buckets, Collisions, Treeification in Java 8)
 * - hashCode() & equals() Contract
 */
public class CollectionsBasics {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   JAVA COLLECTIONS INTERVIEW MASTERY     ");
        System.out.println("==========================================\n");

        demoLists();
        demoSets();
        demoMaps();
        demoQueues();
        demoIterators();
        demoSorting();
        demoUtilities();
    }

    // =========================================================================
    // 1. LIST INTERFACE — Ordered, Index-based, Allows Duplicates
    // =========================================================================
    private static void demoLists() {
        System.out.println("--- 1. LISTS (ArrayList vs LinkedList) ---");

        // ArrayList: Backed by dynamic array. Fast lookup O(1), slow insert/delete O(n)
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Apple"); // Duplicates allowed

        // LinkedList: Doubly linked list. Fast insert/delete O(1) at ends, slow lookup O(n)
        List<String> linkedList = new LinkedList<>(arrayList);
        linkedList.add(1, "Cherry"); // Insert at specific index

        System.out.println("ArrayList  : " + arrayList);
        System.out.println("LinkedList : " + linkedList);
        System.out.println("Element at index 1: " + arrayList.get(1));

        /*
         * ⚠️ INTERVIEW TIP: When does ArrayList resize?
         * - Default initial capacity = 10.
         * - When full, it grows by 50% (newCapacity = oldCapacity + (oldCapacity >> 1)).
         * - Copies elements to a brand new array using System.arraycopy().
         */
        System.out.println();
    }

    // =========================================================================
    // 2. SET INTERFACE — Unordered (mostly), No Duplicates
    // =========================================================================
    private static void demoSets() {
        System.out.println("--- 2. SETS (HashSet, LinkedHashSet, TreeSet) ---");

        List<Integer> numbers = List.of(50, 10, 30, 20, 10, 40);

        // HashSet: Backed by HashMap. O(1) operations. No order guaranteed.
        Set<Integer> hashSet = new HashSet<>(numbers);

        // LinkedHashSet: Maintains INSERTION order. O(1) operations.
        Set<Integer> linkedHashSet = new LinkedHashSet<>(numbers);

        // TreeSet: Backed by Red-Black Tree. Maintains SORTED (Natural) order. O(log n).
        Set<Integer> treeSet = new TreeSet<>(numbers);

        System.out.println("Original List  : " + numbers + " (Notice duplicate 10)");
        System.out.println("HashSet        : " + hashSet + " (No duplicates, random order)");
        System.out.println("LinkedHashSet  : " + linkedHashSet + " (No duplicates, insertion order)");
        System.out.println("TreeSet        : " + treeSet + " (No duplicates, sorted order)");
        System.out.println();
    }

    // =========================================================================
    // 3. MAP INTERFACE — Key-Value Pairs, Unique Keys
    // =========================================================================
    private static void demoMaps() {
        System.out.println("--- 3. MAPS (HashMap Internals & Variations) ---");

        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 90);
        scores.put("Bob", 85);
        scores.put("Charlie", 95);
        scores.put("Alice", 98); // Overwrites previous value for "Alice"

        System.out.println("HashMap: " + scores);

        // Modern Map methods (Java 8+)
        scores.putIfAbsent("Dave", 80);
        int bobScore = scores.getOrDefault("Bob", 0);
        scores.computeIfPresent("Charlie", (key, val) -> val + 5); // Bonus 5 points

        System.out.println("Updated HashMap: " + scores);

        // Variations
        Map<String, Integer> treeMap = new TreeMap<>(scores); // Sorted by Keys
        System.out.println("TreeMap (Sorted by Key): " + treeMap);

        /*
         * ⚠️ INTERVIEW DEEP DIVE: How does HashMap work internally?
         * 1. Hashing: Key's hashCode() is called to determine bucket index: (n - 1) & hash.
         * 2. Collision Handling: If multiple keys land in the same bucket, they form a LinkedList.
         * 3. Treeification (Java 8+): If a bucket's LinkedList exceeds 8 elements (and array size >= 64),
         *    it transforms into a Red-Black Tree (O(log n) lookup instead of O(n)).
         * 4. Load Factor: Default is 0.75. When 75% full, capacity doubles (re-hashing).
         * 
         * ⚠️ THE CONTRACT: If two objects are equal according to equals(), 
         *    they MUST return the exact same hashCode().
         */
        System.out.println();
    }

    // =========================================================================
    // 4. QUEUE & DEQUE — FIFO, Priority, Double-ended
    // =========================================================================
    private static void demoQueues() {
        System.out.println("--- 4. QUEUE & DEQUE ---");

        // PriorityQueue: Elements ordered naturally or by Comparator (Min-Heap by default)
        Queue<Integer> pq = new PriorityQueue<>();
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);

        System.out.print("PriorityQueue polling (Min-Heap): ");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " "); // Prints 10 20 30
        }
        System.out.println();

        // ArrayDeque: Faster than Stack and LinkedList for queue/deque operations
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Front");
        deque.addLast("Back");
        System.out.println("ArrayDeque: " + deque + " | Peek First: " + deque.peekFirst());
        System.out.println();
    }

    // =========================================================================
    // 5. ITERATORS — Fail-Fast vs Fail-Safe
    // =========================================================================
    private static void demoIterators() {
        System.out.println("--- 5. ITERATORS (Fail-Fast vs Fail-Safe) ---");

        // Fail-Fast: Throws ConcurrentModificationException if modified during iteration
        List<String> failFastList = new ArrayList<>(List.of("A", "B", "C"));
        try {
            for (String item : failFastList) {
                if ("B".equals(item)) {
                    failFastList.remove(item); // ❌ Direct structural modification!
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught Expected Exception (Fail-Fast): " + e);
        }

        // Safe way to remove during iteration: Use Iterator's remove() method
        Iterator<String> it = failFastList.iterator();
        while (it.hasNext()) {
            if ("B".equals(it.next())) {
                it.remove(); // ✅ Safe structural modification
            }
        }
        System.out.println("List after safe iterator removal: " + failFastList);

        // Fail-Safe: Iterates over a clone/snapshot. Never throws exception.
        List<String> failSafeList = new CopyOnWriteArrayList<>(List.of("X", "Y", "Z"));
        for (String item : failSafeList) {
            if ("Y".equals(item)) {
                failSafeList.add("NEW"); // ✅ Allowed! Modifies the underlying copy.
            }
        }
        System.out.println("CopyOnWriteArrayList after concurrent edit: " + failSafeList);
        System.out.println();
    }

    // =========================================================================
    // 6. SORTING — Comparable vs Comparator
    // =========================================================================
    private static void demoSorting() {
        System.out.println("--- 6. SORTING (Comparable vs Comparator) ---");

        List<Employee> emps = new ArrayList<>();
        emps.add(new Employee(102, "Alice", 75000));
        emps.add(new Employee(101, "Bob", 60000));
        emps.add(new Employee(103, "Charlie", 90000));

        // 1. Comparable: Natural ordering (implemented inside Employee class by ID)
        Collections.sort(emps);
        System.out.println("Sorted by Natural Order (ID):");
        emps.forEach(e -> System.out.println("  " + e));

        // 2. Comparator: Custom external ordering (e.g., sort by Salary descending)
        emps.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        System.out.println("Sorted by Custom Comparator (Salary Descending):");
        emps.forEach(e -> System.out.println("  " + e));
        System.out.println();
    }

    // =========================================================================
    // 7. UTILITIES & IMMUTABILITY
    // =========================================================================
    private static void demoUtilities() {
        System.out.println("--- 7. COLLECTIONS UTILITIES & IMMUTABILITY ---");

        List<Integer> list = new ArrayList<>(List.of(3, 1, 4, 1, 5, 9));

        System.out.println("Max: " + Collections.max(list));
        System.out.println("Frequency of 1: " + Collections.frequency(list, 1));

        Collections.reverse(list);
        System.out.println("Reversed: " + list);

        // Immutable Collections (Java 9+)
        List<String> immutableList = List.of("Red", "Green", "Blue");
        try {
            immutableList.add("Yellow"); // ❌ Throws UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify List.of() collections: " + e.getClass().getSimpleName());
        }
        System.out.println();
    }
}

// Helper class demonstrating Comparable interface
class Employee implements Comparable<Employee> {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() { return salary; }

    // Natural sorting by ID
    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return String.format("Emp{id=%d, name='%s', salary=%.0f}", id, name, salary);
    }
}
