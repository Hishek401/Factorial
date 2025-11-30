
import java.util.Set;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetDemo {

    public static void main(String[] args) {
        // Demonstrate HashSet: Unordered, unsorted, fastest.
        demonstrateSet(new HashSet<>(), "HashSet (Uses hashing, no order guarantee)");

        // Demonstrate LinkedHashSet: Maintains the order elements were inserted.
        demonstrateSet(new LinkedHashSet<>(), "LinkedHashSet (Maintains insertion order)");

        // Demonstrate TreeSet: Elements are stored in natural sorted order.
        demonstrateSet(new TreeSet<>(), "TreeSet (Maintains natural sorted order)");
    }

    public static void demonstrateSet(Set<String> set, String setName) {
        System.out.println("\n=========================================");
        System.out.println("Demonstrating: " + setName);

        // --- Commonly Used Operations ---
        // 1. Adding elements: The add() method returns false if the element is a duplicate.
        System.out.println("\n--- Adding Elements (add()) ---");
        set.add("Apple");
        set.add("Banana");
        System.out.println("Adding 'Apple' again (Duplicate): " + set.add("Apple")); // Should return false
        set.add("Cherry");
        set.add("Date");

        System.out.println("Current Set (Order depends on implementation): " + set);

        // 2. Size and Empty check
        System.out.println("Size (size()): " + set.size());

        // 3. Checking existence (contains)
        System.out.println("\n--- Checking Existence (contains()) ---");
        System.out.println("Contains 'Banana': " + set.contains("Banana"));
        System.out.println("Contains 'Grape': " + set.contains("Grape"));

        // 4. Removing an element (remove)
        System.out.println("\n--- Removing Elements (remove()) ---");
        System.out.println("Removed 'Banana': " + set.remove("Banana"));
        System.out.println("Removed 'Grape' (Doesn't exist): " + set.remove("Grape")); // Should return false

        System.out.println("Set after removal: " + set);

        // 5. Iterating over the set
        System.out.println("\n--- Iterating (iterator() or enhanced for-loop) ---");
        System.out.print("Elements: ");
        for (String element : set) {
            System.out.print(element + " | ");
        }
        System.out.println();

        // 6. Clearing the set
        System.out.println("\n--- Clearing (clear()) ---");
        set.clear();
        System.out.println("Is Set empty (isEmpty())? " + set.isEmpty());
    }
}
