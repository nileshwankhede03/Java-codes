import java.util.*;

public class VisitorTracker {
    public static void main(String[] args) {
        Set<String> uniqueVisitorIds = new HashSet<>();

        uniqueVisitorIds.add("visitor-101");
        uniqueVisitorIds.add("visitor-205");
        uniqueVisitorIds.add("visitor-101"); // same visitor returns, ignored

        System.out.println("Unique visitors : " + uniqueVisitorIds.size()); // 2
        System.out.println(uniqueVisitorIds.contains("visitor-205")); // true
    }
}
