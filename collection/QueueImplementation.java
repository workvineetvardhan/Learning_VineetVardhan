package collection;
import java.util.*;
/*
Priority Queue

Max Heap
Min Heap

Default MinHeap and Capacity 11

PriorityQueue<Integer> MinHeap=new PriorityQueue<>();

For MaxHeap
PriorityQueue<Integer> MaxHeap=new PriorityQueue<>(Collections.reverseOrder());

Basic Functions 
pq.add()
pq.peak()
pq.poll()   -> Remove and return the top element that it deleted 
pq.remove()
pq.size()


*/
public class QueueImplementation {
    public static void main(String arg[]){
        ArrayList<Integer>nums=new ArrayList<>();
        nums.add(1);
        nums.add(3);
        nums.add(7);
        nums.add(3);
        nums.add(3);

        
        Integer k=1;

        Integer ans=sol(nums,k);
        System.out.println("Answer "+ans);
    }
    public static PriorityQueue<Integer> pop(PriorityQueue<Integer> pq){
        Integer top=pq.peek();
        pq.remove(top);
        return pq;
    }

    public static Integer sol(ArrayList<Integer> nums,Integer k){
         Integer ans=0;
         PriorityQueue<Integer>pq=new PriorityQueue<>();
         int n=nums.size();
         for(int i=0;i<n;i++){
            pq.add(nums.get(i));
         }

         while(pq.size()>k){
            ans+=pq.peek();
            pop(pq);
         }
         return n-ans;
    }
    
}
