import java.util.*;

// package ArraySorting;
// Ranking Employees by salary

public class RankingEmployees {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Riya", 72000),
                new Employee("Aman", 65000),
                new Employee("Priya", 81000)
        };

        Arrays.sort(staff, Comparator.comparingDouble((Employee e) -> e.salary).reversed());

        for (Employee employee : staff) {
            System.out.println(employee.name + " " + employee.salary);
        }
    }
}
