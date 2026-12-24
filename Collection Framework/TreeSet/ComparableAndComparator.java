import java.util.Comparator;
import java.util.TreeSet;

// TreeSet madhe custom object sathi he both option use krtat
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

    @Override
    public String toString() {
        return " [ name = " + name + ", salary = " + salary + "]";
    }

}

public class ComparableAndComparator {
    public static void main(String[] args) {
        TreeSet<Employee> bySalary = new TreeSet<>();
        bySalary.add(new Employee("Ana", 75000));
        bySalary.add(new Employee("Ben", 62000));
        // Uses compareTo: lowest salary iterates first.
        // System.out.println(bySalary);

        TreeSet<Employee> byName = new TreeSet<>(Comparator.comparing(e -> e.name));
        byName.add(new Employee("Ana", 75000));
        byName.add(new Employee("Ben", 62000));
        // Uses the supplied Comparator instead: alphabetical by name.

        System.out.println(byName);
    }
}
