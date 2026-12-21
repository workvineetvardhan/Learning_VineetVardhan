package collection;

import java.util.*;

/*
OPERATIONS
- Adding 
- Accessing 
- Checking Existence 
- Sorting 
- Remove (Index and Value)

LIST
- ArrayList 
- LinkedList
- Vector
- Stack
- AbstractList
- AbstractSequentialList
*/

public class ListImplementation {

    public static void main(String[] args) {

     
        // 1. ArrayList
      
        System.out.println(" 1. ArrayList");
        ArrayList<Integer> arrayList = new ArrayList<>();

        // Adding
        arrayList.add(30);
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(1, 40); // Add at index 1
        System.out.println("After adding: " + arrayList);

        // Accessing
        System.out.println("Element at index 2: " + arrayList.get(2));
        System.out.print("Iterating: ");
        for (int i = 0; i < arrayList.size(); i++) {
            System.out.print(arrayList.get(i) + " ");
        }
        System.out.println();

        // Checking Existence
        System.out.println("Contains 20? " + arrayList.contains(20));
        System.out.println("Index of 40: " + arrayList.indexOf(40));
        System.out.println("Is empty? " + arrayList.isEmpty());

        // Sorting
        arrayList.sort(null); // Natural ascending order
        System.out.println("Sorted (Asc): " + arrayList);

        // Remove (Index and Value)
        arrayList.remove(1);                    // Removes element at index 1
        arrayList.remove(Integer.valueOf(30));  // Removes value 30
        System.out.println("After removals: " + arrayList);


      
        // 2. LinkedList
     
        System.out.println("\n 2. LinkedList ");
        LinkedList<Integer> linkedList = new LinkedList<>();

        // Adding
        linkedList.add(20);
        linkedList.addFirst(10);
        linkedList.addLast(30);
        linkedList.add(1, 5);
        System.out.println("After adding: " + linkedList);

        // Accessing
        System.out.println("First: " + linkedList.getFirst());
        System.out.println("Last: " + linkedList.getLast());
        System.out.println("At index 2: " + linkedList.get(2));

        // Checking Existence
        System.out.println("Contains 10? " + linkedList.contains(10));
        System.out.println("Index of 30: " + linkedList.indexOf(30));

        // Sorting
        Collections.sort(linkedList);
        System.out.println("Sorted (Asc): " + linkedList);

        // Remove (Index and Value)
        linkedList.remove(0);                    // By index
        linkedList.remove(Integer.valueOf(30));  // By value
        linkedList.removeFirst();                // Extra LinkedList method
        System.out.println("After removals: " + linkedList);


       
        // 3. Vector (Legacy, Thread-Safe)
       
        System.out.println("\n 3. Vector ");
        Vector<Integer> vector = new Vector<>();

        // Adding
        vector.add(50);
        vector.add(10);
        vector.addElement(30); // Legacy method
        vector.add(1, 20);
        System.out.println("After adding: " + vector);

        // Accessing
        System.out.println("Element at index 1: " + vector.get(1));
        System.out.println("First element: " + vector.firstElement());
        System.out.println("Last element: " + vector.lastElement());

        // Checking Existence
        System.out.println("Contains 50? " + vector.contains(50));
        System.out.println("Index of 30: " + vector.indexOf(30));

        // Sorting
        vector.sort(Comparator.reverseOrder()); // Descending order example
        System.out.println("Sorted (Desc): " + vector);

        // Remove (Index and Value)
        vector.remove(0);                    // By index
        vector.remove(Integer.valueOf(20));  // By value
        System.out.println("After removals: " + vector);


       
        // 4. Stack (Legacy, LIFO)
       
        System.out.println("\n===== 4. Stack =====");
        Stack<Integer> stack = new Stack<>();

        // Adding
        stack.push(40);
        stack.push(10);
        stack.push(30);
        stack.push(20);
        System.out.println("After pushing: " + stack);

        // Accessing
        System.out.println("Top element (peek): " + stack.peek());
        System.out.println("Element at index 1: " + stack.get(1));

        // Checking Existence
        System.out.println("Is empty? " + stack.empty());
        System.out.println("Search 30 (1-based from top): " + stack.search(30));
        System.out.println("Contains 40? " + stack.contains(40));

        // Sorting
        Collections.sort(stack);
        System.out.println("Sorted (Asc): " + stack);

        // Remove (Index, Value, and LIFO pop)
        System.out.println("Popped top element: " + stack.pop()); // LIFO remove
        stack.remove(0);                                          // By index
        stack.remove(Integer.valueOf(30));                        // By value
        System.out.println("After removals: " + stack);


        // 5. AbstractList (Abstract Class)
   
        // Cannot be instantiated directly with 'new AbstractList<>()'
        // Here we use an anonymous subclass backed by a simple list
        System.out.println("\n 5. AbstractList ");
        List<Integer> backingListForAbstract = new ArrayList<>();
        AbstractList<Integer> abstractList = new AbstractList<Integer>() {
            @Override
            public Integer get(int index) {
                return backingListForAbstract.get(index);
            }

            @Override
            public int size() {
                return backingListForAbstract.size();
            }

            @Override
            public void add(int index, Integer element) {
                backingListForAbstract.add(index, element);
            }

            @Override
            public Integer set(int index, Integer element) {
                return backingListForAbstract.set(index, element);
            }

            @Override
            public Integer remove(int index) {
                return backingListForAbstract.remove(index);
            }
        };

        // Adding
        abstractList.add(300);
        abstractList.add(100);
        abstractList.add(200);
        System.out.println("After adding: " + abstractList);

        // Accessing
        System.out.println("Element at index 1: " + abstractList.get(1));

        // Checking Existence
        System.out.println("Contains 200? " + abstractList.contains(200));
        System.out.println("Index of 100: " + abstractList.indexOf(100));

        // Sorting
        abstractList.sort(null);
        System.out.println("Sorted (Asc): " + abstractList);

        // Remove (Index and Value)
        abstractList.remove(0);                     // By index
        abstractList.remove(Integer.valueOf(300));  // By value
        System.out.println("After removals: " + abstractList);


       
        // 6. AbstractSequentialList (Abstract Class)
       
        // Cannot be instantiated directly; requires listIterator() and size()
        System.out.println("\n 6. AbstractSequentialList ");
        List<Integer> backingListForSeq = new LinkedList<>();
        AbstractSequentialList<Integer> seqList = new AbstractSequentialList<Integer>() {
            @Override
            public ListIterator<Integer> listIterator(int index) {
                return backingListForSeq.listIterator(index);
            }

            @Override
            public int size() {
                return backingListForSeq.size();
            }
        };

        // Adding
        seqList.add(90);
        seqList.add(30);
        seqList.add(60);
        System.out.println("After adding: " + seqList);

        // Accessing
        System.out.println("Element at index 1: " + seqList.get(1));

        // Checking Existence
        System.out.println("Contains 60? " + seqList.contains(60));
        System.out.println("Index of 30: " + seqList.indexOf(30));

        // Sorting
        seqList.sort(null);
        System.out.println("Sorted (Asc): " + seqList);

        // Remove (Index and Value)
        seqList.remove(1);                     // By index
        seqList.remove(Integer.valueOf(90));   // By value
        System.out.println("After removals: " + seqList);
    }
}

