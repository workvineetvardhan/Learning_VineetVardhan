package collection;
import java.util.*;

/*
ArrayList 
Oprations 
- Adding 
- Showing 
- Checking Existence 
- Sorting 
- Remove (Index and value)

 */







public class ListImplementation {
    
    public static void main(String arg[]){
    //    ArrayList<String>list =new ArrayList<>();
    //    list.add("Vineet");
    //    list.add("Raj");
    //    list.add("Sujay");


    //    // Sort 
    //    list.sort(null);
    //    for(int i=0;i<list.size();i++){
    //     System.out.println(list.get(i));
    //    }
       // Using Comparator 
       ArrayList<Integer> l=new ArrayList<>();

       l.add(1);
       l.add(3);
       l.add(2);
       
       l.remove(1);
       for(int i=0;i<l.size();i++){
        System.out.println(l.get(i));
     }
     

    

    }
}


