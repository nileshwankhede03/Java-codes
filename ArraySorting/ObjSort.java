import java.util.*;

class Employee implements Comparable<Employee> {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.salary, other.salary);
    }
}

public class ObjSort {
    public static void main(String[] args) {
        // Array of object's in java
        Employee[] staff = {
                new Employee("Nilesh", 99000),
                new Employee("Sanjana", 97737),
                new Employee("Aditi", 95000)
        };

        Arrays.sort(staff); // uses compareTo automatically, ascending by salary

        for (Employee value : staff) {
            System.out.println(value.name + " -> " + value.salary);
        }
    }
}
