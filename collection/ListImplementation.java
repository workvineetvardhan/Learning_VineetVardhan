package collection;
import java.util.*;

/*
OPRATIONS

- Adding 
- Accessing 
- Checking Existence 
- Sorting 
- Remove (Index and value)

LIST

ArrayList 
LinkedList
Vector
Stack
AbstractList
AbstractSquentialList

 */







public class ListImplementation {
    
    public static void main(String arg[]){
    
       ArrayList<Integer> l=new ArrayList<>();

       l.add(1);
       l.add(3);
       l.add(2);
       
       l.remove(1);
       for(int i=0;i<l.size();i++){
        System.out.println(l.get(i));


        LinkedList<Integer>linkedList=new LinkedList<>();
        Vector<Integer>vector=new Vector<>();
        Stack<Integer>stack=new Stack<>();
        
        // LinkedList 
        linkedList.add(1);
        linkedList.addFirst(2);
        linkedList.addLast(4);
        
     }
     

    

    }
}


