// Math.round(float-or-double)  : round karun deto answer
// Math.round(3.5)      op will 3
// Math.round(3.6)      op will 4  

public class Program2 {
    public static void main(String[] args) {
        // Formatting Numbers in Output

        double pi = 3.14159265;

        System.out.println(Math.round(3.6));

        // 2 ways for formatted output

        System.out.println(Math.round(pi * 100.00)/100.00); // 3.14
        // 3.14159265 * 100 = 314.159265
        // Math.round(314.159265) // 314
        // 314/100 = 3.14
        System.out.printf("%.2f", pi); // 3.14
    }
}
