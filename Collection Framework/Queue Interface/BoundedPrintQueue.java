import java.util.concurrent.ArrayBlockingQueue;

public class BoundedPrintQueue {
    public static void main(String[] args) {
        ArrayBlockingQueue<String> jobs = new ArrayBlockingQueue<>(3);

        String[] submissions = { "Report.pdf", "Invoice.pdf", "Photo.pdf", "Contract.pdf" };

        for (String job : submissions) {
            if (jobs.offer(job)) {
                System.out.println("Queued: " + job);
            } else {
                System.out.println("Rejected, queue full: " + job);
            }
        }
    }
}

// Queued: Report.pdf
// Queued: Invoice.pdf
// Queued: Photo.pdf
// Rejected, queue full: Contract.pdf