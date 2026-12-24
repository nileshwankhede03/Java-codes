public class InterruptedExceptionDemo {
    public static void main(String[] args) {
        try {
            Thread.sleep(1000); // Thread.sleep declares throws InterruptedException
        } catch (InterruptedException e) {
            System.out.println("Sleep was interrupted: " + e.getMessage());
        }
    }
}
