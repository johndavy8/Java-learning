import java.util.*;

/**
 * Data Structures & Algorithms — Common Interview Problems
 * 
 * Topics covered:
 * - Searching (Linear, Binary Search)
 * - Sorting (Bubble Sort, Quick overview)
 * - Stack & Queue using collections
 * - Linked List basics
 * - Common patterns (Two Pointer, Sliding Window)
 */
public class DSABasics {

    public static void main(String[] args) {

        // ==========================================
        // 1. BINARY SEARCH
        // ==========================================
        System.out.println("=== Binary Search ===");
        int[] sorted = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int target = 23;
        int index = binarySearch(sorted, target);
        System.out.println("Found " + target + " at index: " + index);

        // ==========================================
        // 2. SORTING — Bubble Sort
        // ==========================================
        System.out.println("\n=== Bubble Sort ===");
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Before: " + Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("After:  " + Arrays.toString(arr));

        // ==========================================
        // 3. STACK (LIFO)
        // ==========================================
        System.out.println("\n=== Stack ===");
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Stack: " + stack);
        System.out.println("Pop: " + stack.pop());
        System.out.println("Peek: " + stack.peek());

        // ==========================================
        // 4. TWO POINTER — Find pair with target sum
        // ==========================================
        System.out.println("\n=== Two Pointer ===");
        int[] nums = {1, 2, 3, 4, 6, 8, 9};
        int targetSum = 10;
        int[] pair = twoPointerSum(nums, targetSum);
        if (pair != null) {
            System.out.println("Pair with sum " + targetSum + ": [" + pair[0] + ", " + pair[1] + "]");
        }

        // ==========================================
        // 5. REVERSE A STRING
        // ==========================================
        System.out.println("\n=== Reverse String ===");
        String original = "Hello Java";
        String reversed = new StringBuilder(original).reverse().toString();
        System.out.println(original + " → " + reversed);

        // ==========================================
        // 6. CHECK PALINDROME
        // ==========================================
        System.out.println("\n=== Palindrome Check ===");
        System.out.println("madam → " + isPalindrome("madam"));
        System.out.println("hello → " + isPalindrome("hello"));

        // ==========================================
        // 7. FIND DUPLICATES IN ARRAY
        // ==========================================
        System.out.println("\n=== Find Duplicates ===");
        int[] withDups = {1, 3, 5, 3, 7, 5, 9};
        Set<Integer> duplicates = findDuplicates(withDups);
        System.out.println("Duplicates: " + duplicates);
    }

    // Binary search — O(log n)
    static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;  // avoids overflow
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    // Bubble sort — O(n²)
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;  // optimization: already sorted
        }
    }

    // Two pointer technique — O(n) on sorted array
    static int[] twoPointerSum(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) return new int[]{arr[left], arr[right]};
            else if (sum < target) left++;
            else right--;
        }
        return null;
    }

    static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    static Set<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        for (int num : arr) {
            if (!seen.add(num)) duplicates.add(num);
        }
        return duplicates;
    }
}
