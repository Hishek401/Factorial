
import java.util.Map;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class MapDemo {

    public static void main(String[] args) {
        // Demonstrate HashMap: Unordered, unsorted, fastest.
        demonstrateMap(new HashMap<>(), "HashMap (Uses hashing, no order guarantee)");

        // Demonstrate LinkedHashMap: Maintains the order keys were inserted.
        demonstrateMap(new LinkedHashMap<>(), "LinkedHashMap (Maintains insertion order of keys)");

        // Demonstrate TreeMap: Keys are stored in natural sorted order.
        demonstrateMap(new TreeMap<>(), "TreeMap (Maintains natural sorted order of keys)");
    }

    public static void demonstrateMap(Map<Integer, String> map, String mapName) {
        System.out.println("\n=========================================");
        System.out.println("Demonstrating: " + mapName);

        // --- Commonly Used Operations ---
        // 1. Adding elements: put(key, value)
        System.out.println("\n--- Adding/Updating Entries (put()) ---");
        map.put(30, "Charlie");
        map.put(10, "Alice");
        map.put(20, "Bob");

        // Overwriting a value for an existing key
        String oldValue = map.put(10, "Adam"); // Replaces "Alice", returns old value
        System.out.println("Overwrote key 10. Old value was: " + oldValue);

        System.out.println("Current Map (Order depends on implementation): " + map);

        // 2. Retrieving a value (get)
        System.out.println("\n--- Retrieving Values (get()) ---");
        System.out.println("Value for Key 20: " + map.get(20));
        System.out.println("Value for Key 99 (Missing): " + map.get(99)); // Returns null

        // 3. Checking existence
        System.out.println("\n--- Checking Existence (containsKey/containsValue) ---");
        System.out.println("Contains Key 30: " + map.containsKey(30));
        System.out.println("Contains Value 'Bob': " + map.containsValue("Bob"));

        // 4. Removing an element (remove)
        System.out.println("\n--- Removing Entries (remove()) ---");
        System.out.println("Removed entry for Key 20: " + map.remove(20)); // Returns the removed value

        System.out.println("Map after removal: " + map);

        // 5. Iterating over the map
        System.out.println("\n--- Iterating (keySet(), values(), entrySet()) ---");

        // Iterate over Keys
        System.out.print("Keys: ");
        for (Integer key : map.keySet()) {
            System.out.print(key + " ");
        }
        System.out.println();

        // Iterate over Entries (Key-Value Pairs)
        System.out.print("Entries: ");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.print(entry.getKey() + "=" + entry.getValue() + " | ");
        }
        System.out.println();
    }
}
