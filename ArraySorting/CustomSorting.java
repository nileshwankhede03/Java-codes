import java.util.*;

public class CustomSorting {
    public static void main(String[] args) {
        String[] words = { "banana", "kiwi", "apple", "fig" };

        Arrays.sort(words, (a, b) -> a.length() - b.length());
        System.out.println(Arrays.toString(words)); // sorted shortest to longest

        Employee[] staff = {
                new Employee("Riya", 72000),
                new Employee("Aman", 65000)
        };

        Arrays.sort(staff, Comparator.comparingDouble(e -> e.salary));

        for (Employee employee : staff) {
            System.out.println(employee.salary);
        }
    }
}
