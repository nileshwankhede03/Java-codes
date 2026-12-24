import java.util.PriorityQueue;

public class BinaryHeapUnderneath {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(10);
        pq.offer(20);
        pq.offer(15);

        System.out.println(pq.peek()); // 10, always the array's first slot, O(1)
    }
}
