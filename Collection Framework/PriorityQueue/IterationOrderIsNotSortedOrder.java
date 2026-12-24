import java.util.PriorityQueue;

public class IterationOrderIsNotSortedOrder {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);

        for (int value : pq) {
            System.out.print(value + " ");
        }

        // 10 30 20, array order, sorted only at the root

        // poll() min elem bhettato and delete hoto jar sorted java asel trr again and
        // again call karav lagel poll() but original Queue delete hoil ashane so copy
        // banau and aapan kru code

        PriorityQueue<Integer> copy = new PriorityQueue<>(pq);

        // System.out.println(copy.isEmpty()); // false

        while (!(copy.isEmpty())) {
            System.out.print(copy.poll() + " ");
        }
        // 10 20 30, always fully sorted, because poll drains in priority order
    }
}

/*
 * आत्तापर्यंत आपण शिकलेल्या इतर Queue Implementations प्रमाणेच साधी
 * PriorityQueue ही Thread-Safe नाही.
 * 
 * म्हणजेच, एकाच वेळी अनेक Threads Queue मध्ये Elements Add (Producer) आणि
 * Remove (Consumer) करत असतील, तर समस्या निर्माण होऊ शकते.
 * 
 * अशा वेळी Java मध्ये java.util.concurrent.PriorityBlockingQueue ही वेगळी Class
 * वापरली जाते.
 * 
 * ही Concurrent Producers आणि Consumers सोबत काम करण्यासाठी तयार केली आहे.
 * 
 * थोडक्यात:
 * - PriorityQueue → सामान्यतः Single-Threaded Access साठी.
 * - PriorityBlockingQueue → Multiple Threads कडून सुरक्षितपणे Access
 * करण्यासाठी.
 * लक्षात ठेवा: साधी PriorityQueue वापरताना एकाच वेळी अनेक Threads कडून Access
 * होत नाही याची काळजी घ्या.
 */