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

public class ShallowDeepCopyX {
    public static void main(String[] args) {
        Employee[] originalStaff = { new Employee("Riya", 72000) };

        Employee[] deepCopy = new Employee[originalStaff.length];
        for (int i = 0; i < deepCopy.length; i++) {
            deepCopy[i] = new Employee(originalStaff[i].name, originalStaff[i].salary);
        }

        deepCopy[0].salary = 50000;
        System.out.println(originalStaff[0].salary); // 90000.0, unaffected this time

    }
}
