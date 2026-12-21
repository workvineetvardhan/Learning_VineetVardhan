package collection;

import java.util.*;
import java.util.concurrent.CopyOnWriteArraySet;

/*
OPERATIONS
- Adding 
- Accessing (Iterating - Sets have no index get(i))
- Checking Existence 
- Sorting 
- Remove (By value - Sets have no index remove(i))

SET
- HashSet
- LinkedHashSet
- TreeSet
- EnumSet
- CopyOnWriteArraySet
- AbstractSet (Abstract Class)
*/

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY
}

public class SetImplementation {

    public static void main(String[] args) {

     
        // 1. HashSet (Unordered, Fast O(1))
      
        System.out.println("  1. HashSet  ");
        HashSet<Integer> hashSet = new HashSet<>();

        // Adding
        hashSet.add(30);
        hashSet.add(10);
        hashSet.add(20);
        hashSet.add(10); // Duplicate ignored
        hashSet.add(null); // One null allowed
        System.out.println("After adding: " + hashSet);

        // Accessing (No get(index), use for-each or Iterator)
        System.out.print("Iterating: ");
        for (Integer num : hashSet) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Checking Existence
        System.out.println("Contains 20? " + hashSet.contains(20));
        System.out.println("Is empty? " + hashSet.isEmpty());
        System.out.println("Size: " + hashSet.size());

        // Sorting (HashSet is unordered; remove null first, then convert to List or TreeSet)
        hashSet.remove(null);
        List<Integer> sortedFromHash = new ArrayList<>(hashSet);
        Collections.sort(sortedFromHash);
        System.out.println("Sorted view (via List): " + sortedFromHash);

        // Remove (By value only)
        hashSet.remove(30);
        System.out.println("After removing 30: " + hashSet);



        // 2. LinkedHashSet (Maintains Insertion Order)
       
        System.out.println("\n 2. LinkedHashSet  ");
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();

        // Adding
        linkedHashSet.add(30);
        linkedHashSet.add(10);
        linkedHashSet.add(20);
        linkedHashSet.add(10); // Duplicate ignored
        linkedHashSet.add(null); // One null allowed
        System.out.println("After adding (Insertion Order): " + linkedHashSet);

        // Accessing
        System.out.print("Iterating: ");
        Iterator<Integer> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // Checking Existence
        System.out.println("Contains 10? " + linkedHashSet.contains(10));
        System.out.println("Is empty? " + linkedHashSet.isEmpty());

        // Sorting (Convert to TreeSet or List after removing null)
        linkedHashSet.remove(null);
        TreeSet<Integer> sortedFromLinked = new TreeSet<>(linkedHashSet);
        System.out.println("Sorted view (via TreeSet): " + sortedFromLinked);

        // Remove (By value)
        linkedHashSet.remove(20);
        System.out.println("After removing 20: " + linkedHashSet);


        // 3. TreeSet (Always Sorted, Red-Black Tree)
    
        System.out.println("\n 3. TreeSet  ");
        TreeSet<Integer> treeSet = new TreeSet<>();

        // Adding (Does NOT allow null)
        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(30);
        treeSet.add(20);
        treeSet.add(40);
        treeSet.add(10); // Duplicate ignored
        System.out.println("After adding (Auto-Sorted): " + treeSet);

        // Accessing (NavigableSet methods)
        System.out.println("First (Smallest): " + treeSet.first());
        System.out.println("Last (Largest): " + treeSet.last());
        System.out.println("Higher than 20: " + treeSet.higher(20));
        System.out.println("Lower than 20: " + treeSet.lower(20));
        System.out.println("SubSet (20 to 40): " + treeSet.subSet(20, true, 40, true));

        // Checking Existence
        System.out.println("Contains 30? " + treeSet.contains(30));
        System.out.println("Is empty? " + treeSet.isEmpty());

        // Sorting (Already sorted ascending; can view descending)
        System.out.println("Descending view: " + treeSet.descendingSet());

        // Remove (By value & poll methods)
        treeSet.remove(30);
        System.out.println("Poll First: " + treeSet.pollFirst());
        System.out.println("Poll Last: " + treeSet.pollLast());
        System.out.println("After removals: " + treeSet);


    
        // 4. EnumSet (Specialized for Enums, Ultra-Fast)
     
        System.out.println("\n 4. EnumSet  ");
        // Cannot use 'new EnumSet<>()'; use static factory methods
        EnumSet<Day> enumSet = EnumSet.of(Day.MONDAY, Day.WEDNESDAY, Day.FRIDAY);

        // Adding
        enumSet.add(Day.TUESDAY);
        System.out.println("After adding (Enum order): " + enumSet);

        // Accessing
        System.out.print("Iterating: ");
        for (Day d : enumSet) {
            System.out.print(d + " ");
        }
        System.out.println();

        // Checking Existence
        System.out.println("Contains FRIDAY? " + enumSet.contains(Day.FRIDAY));
        System.out.println("Is empty? " + enumSet.isEmpty());

        // Sorting (Always sorted in enum declaration order)
        System.out.println("Already in enum declaration order: " + enumSet);

        // Remove (By value)
        enumSet.remove(Day.WEDNESDAY);
        System.out.println("After removing WEDNESDAY: " + enumSet);


        
        // 5. CopyOnWriteArraySet (Thread-Safe)
        
        System.out.println("\n 5. CopyOnWriteArraySet ");
        CopyOnWriteArraySet<Integer> cowSet = new CopyOnWriteArraySet<>();

        // Adding
        cowSet.add(100);
        cowSet.add(50);
        cowSet.add(75);
        cowSet.add(100); // Duplicate ignored
        System.out.println("After adding: " + cowSet);

        // Accessing (Safe to modify while iterating)
        System.out.print("Iterating & safe add: ");
        for (Integer num : cowSet) {
            System.out.print(num + " ");
            cowSet.add(200); // No ConcurrentModificationException
        }
        System.out.println("\nAfter loop: " + cowSet);

        // Checking Existence
        System.out.println("Contains 50? " + cowSet.contains(50));

        // Sorting (Convert to List to sort)
        List<Integer> sortedCow = new ArrayList<>(cowSet);
        Collections.sort(sortedCow);
        System.out.println("Sorted view: " + sortedCow);

        // Remove (By value)
        cowSet.remove(200);
        System.out.println("After removing 200: " + cowSet);


        
        // 6. AbstractSet (Abstract Class)
        
        // Cannot be instantiated directly; requires iterator() and size()
        System.out.println("\n 6. AbstractSet ");
        Set<Integer> backingSet = new HashSet<>();
        AbstractSet<Integer> abstractSet = new AbstractSet<Integer>() {
            @Override
            public Iterator<Integer> iterator() {
                return backingSet.iterator();
            }

            @Override
            public int size() {
                return backingSet.size();
            }

            @Override
            public boolean add(Integer e) {
                return backingSet.add(e);
            }
        };

        // Adding
        abstractSet.add(9);
        abstractSet.add(3);
        abstractSet.add(6);
        abstractSet.add(9); // Duplicate ignored
        System.out.println("After adding: " + abstractSet);

        // Accessing
        System.out.print("Iterating: ");
        for (Integer num : abstractSet) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Checking Existence
        System.out.println("Contains 6? " + abstractSet.contains(6));
        System.out.println("Is empty? " + abstractSet.isEmpty());

        // Sorting (Via TreeSet)
        System.out.println("Sorted view: " + new TreeSet<>(abstractSet));

        // Remove (By value)
        abstractSet.remove(3);
        System.out.println("After removing 3: " + abstractSet);
    }
}
