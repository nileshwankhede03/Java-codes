import java.util.*;

public class ListAndDeque {
    public static void main(String[] args) {
        Deque<String> requests = new LinkedList<>();

        requests.offerLast("Request 1");
        requests.offerLast("Request 2");
        requests.offerFirst("Priority request");

        // System.out.println(requests); // [Priority request, Request 1, Request 2]

        System.out.println(requests.pollFirst()); // Priority request
        // pollFirst() सुरुवातीचा Element Return करते आणि त्याला Queue मधून Remove करते.

        System.out.println(requests); // [Request 1, Request 2]
    }
}
