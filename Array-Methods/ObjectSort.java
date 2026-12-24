import java.util.*;

class Employee implements Comparable<Employee> {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee other) {
        return Double.compare(this.salary, other.salary);
    }

}

public class ObjectSort {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Riya", 72000),
                new Employee("Aman", 65000),
        };

        Arrays.sort(staff, Comparator.comparingDouble((e) -> e.salary));

        // Arrays.sort(staff);

        for (Employee employee : staff) {
            System.out.println(employee.name + " - " + employee.salary);
        }
    }
}
