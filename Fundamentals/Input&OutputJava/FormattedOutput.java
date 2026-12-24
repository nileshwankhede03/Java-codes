
// %s  → String
// %d  → integer
// %f  → floating point
// %.2f → floating point, 2 decimal places
// %n  → platform-correct new line
// use printf() method

// print()
//    ↓
// plain output

// println()
//    ↓
// plain output + newline

// printf()
//    ↓
// formatted output using % placeholders

public class FormattedOutput {
    public static void main(String[] args) {
        // String name = "Nilesh";
        // int age = 22;
        // double salary = 25000.5678;

        // 1. print()/println()ki problem

        // System.out.println("Name: " + name);
        // System.out.println("Age: " + age);
        // System.out.println("Salary: " + salary);
        // Kaam karega, but agar tumhe salary ko exactly 2 decimal places me dikhana ho:
        // 25000.57
        // to printf() useful hai.

        // String name = "Nilesh";
        // int age = 23;

        // System.out.printf("Name is : %s and age is %d", name, age);

        String name = "Nilesh";
        int age = 22;
        double price = 99.5;
        double price2 = 99.5678; // 2 Fixed decimal places
        // %n → New line
        // Multiple placeholders
        System.out.printf("Name is : %s", name);
        System.out.printf("Age is : %d", age);
        System.out.printf("price is : %f", price);
        System.out.printf("Salary is : %.2f", price2);
        System.out.println();
        System.out.printf("Hello\nWorld");
        System.out.println();
        System.out.printf("Name : %s, Age : %d, Marks : %.2f ", name, age, price2);

        // Java me printf() aur String.format() dono same formatting syntax use karte
        // hain.
        // printf()
        // ↓
        // format karo
        // ↓
        // directly console par print

        // String.format()
        // ↓
        // format karo
        // ↓
        // String return karo

        String result = String.format("Name : %s , Age is : %d", name, age);
        System.out.println(result);

        System.out.println("User: Nilesh");
        System.err.println("WARNING: Database is slow");
        System.out.println("Age: 22");

        // System.out → actual result
        // System.err → errors / warnings / diagnostics
    }
}
