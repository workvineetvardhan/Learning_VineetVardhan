package collection;
import java.util.*;

/*
Default 16 bucket capacity 
75% load factor and then 2X Growth Factor 

Methods 
map.put(k, v)
map.putIfAbsent(k, v)
map.get(k)
map.getOrDefault(k, defaultVal)
map.containsKey(k)
map.containsValue(v)
map.remove(k)
map.size()
map.isEmpty()
map.clear()
*/

public class MapImplementation {
    public static void main(String[] args) {
        HashMap<Integer, Integer> mp = new HashMap<>();


        // Input (Adding / Updating)

        mp.put(1, 100);
        mp.put(2, 200);
        mp.put(3, 300);
        mp.put(1, 150);            // Updates key 1 (100 -> 150)
        mp.putIfAbsent(2, 999);    // Ignored (key 2 already exists)
        mp.putIfAbsent(4, 400);    // Added (key 4 is missing)

        // Access (Getting & Checking)

        System.out.println("Value of key 1: " + mp.get(1));                        // 150
        System.out.println("Value of key 99 (missing): " + mp.get(99));            // null
        System.out.println("Get key 99 or default: " + mp.getOrDefault(99, 0));    // 0

        System.out.println("Contains key 2? " + mp.containsKey(2));                // true
        System.out.println("Contains value 300? " + mp.containsValue(300));        // true
        System.out.println("Size: " + mp.size());                                  // 4
        System.out.println("Is empty? " + mp.isEmpty());                           // false


        // Output (Printing & Iterating)
 
        System.out.println("\nFull Map: " + mp);

        System.out.println("\n--- Using entrySet() (Best for Key + Value) ---");
        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\n--- Using keySet() ---");
        for (Integer key : mp.keySet()) {
            System.out.println("Key: " + key + ", Value: " + mp.get(key));
        }

        System.out.println("\n--- Using values() ---");
        for (Integer val : mp.values()) {
            System.out.print(val + " ");
        }
        System.out.println();

        // Remove & Clear
     
        Integer removed = mp.remove(3); // Removes key 3 and returns 300
        System.out.println("\nRemoved key 3, value was: " + removed);
        System.out.println("Map after remove: " + mp);

        mp.clear(); // Removes all entries
        System.out.println("Map after clear: " + mp);
        System.out.println("Is empty now? " + mp.isEmpty()); // true
    }
}
