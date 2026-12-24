import java.util.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "name : " + this.name + ", salary :" + this.salary;
    }
}

public class ShallowDeepCopy {
    public static void main(String[] args) {
        Employee[] originalStaff = { new Employee("Riya", 72000) };
        Employee[] shallowCopy = originalStaff;
        // System.out.println(Arrays.toString(shallowCopy));

        shallowCopy[0].salary = 90000; // mutates the one shared Employee object
        System.out.println(originalStaff[0].salary); // 90000.0, changed too

    }
}
