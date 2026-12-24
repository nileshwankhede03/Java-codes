
public class SystemExitDemo {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try, about to exit");
            System.exit(0);
        } finally {
            System.out.println("This line never prints");
        }
    }
}

// Inside try, about to exit

