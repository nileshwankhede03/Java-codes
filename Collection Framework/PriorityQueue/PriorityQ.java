/*
 * PriorityQueue ही अशी Queue आहे, जी Elements कोणत्या क्रमाने Add केले गेले
 * यापेक्षा त्यांच्या Priority (प्राधान्य) नुसार त्यांना व्यवस्थित ठेवते.
 * By Default, PriorityQueue Natural Ordering (Ascending Order) वापरते.
 * म्हणजेच, सर्वात लहान Element हा नेहमी Queue च्या Head वर असतो आणि poll()
 * केल्यावर तोच सर्वात आधी बाहेर येतो.
 * यासाठी कोणता Element आधी Add केला किंवा नंतर किती Elements Add झाले, याने
 * काही फरक पडत नाही.
 * 
 * फक्त एकच फरक आहे: Queue च्या Head वर कोणता Element असेल हे बदलते.
 * - सामान्य Queue → जो आधी Add झाला, तो आधी बाहेर येतो (FIFO).
 * - PriorityQueue → ज्याची Priority जास्त आहे, तो आधी बाहेर येतो.
 */

import java.util.*;

public class PriorityQ {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>();

        pq.offer(40);
        pq.offer(10);
        pq.offer(30);

        System.out.println(pq.poll()); // 10, the smallest value, not 40, the first one added
        System.out.println(pq.poll()); // 30
    }
}