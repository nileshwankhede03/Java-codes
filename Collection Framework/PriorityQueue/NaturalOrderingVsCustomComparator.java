import java.util.Comparator;
import java.util.PriorityQueue;

public class NaturalOrderingVsCustomComparator {
    public static void main(String[] args) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(40);
        minHeap.offer(10);
        minHeap.offer(70);
        System.out.println(minHeap.poll()); // 10, smallest first, natural ordering

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.offer(40);
        maxHeap.offer(10);
        maxHeap.offer(70);
        System.out.println(maxHeap.poll()); // 70, largest first, reversed ordering
    }
}
/*
Constructor	                                                 Ordering	                    poll() मध्ये
*new PriorityQueue<>()	                                Natural Ordering	            Smallest First
*new PriorityQueue<>(Comparator.reverseOrder())	        Reverse Natural Ordering	    Largest First
*new PriorityQueue<>(comparator)	                        Custom Ordering	            Comparator च्या नियमानुसार

लक्षात ठेवा:
- Comparable → Class स्वतःची Natural Ordering ठरवते.
- Comparator → आपण बाहेरून Ordering चा नियम देतो.
- Comparator.reverseOrder() → Natural Ordering उलटवतो.
- Default PriorityQueue → Min-Heap.
- Reverse Order PriorityQueue → Max-Heap.
*/