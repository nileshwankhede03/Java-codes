import java.util.Queue;
import java.util.LinkedList;

public class PrintQueue {
    public static void main(String[] args) {
        Queue<String> jobs = new LinkedList<>();

        jobs.offer("Report.pdf");
        jobs.offer("Invoice.pdf");
        jobs.offer("Photo.pdf");

        while (!(jobs.isEmpty())) {
            System.out.println("Printing: " + jobs.poll());
        }

        // Printing: Report.pdf
        // Printing: Invoice.pdf
        // Printing: Photo.pdf
    }
}
