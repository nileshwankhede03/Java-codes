/*
payslipSummary() ही Method फक्त एकदाच Employee Class मध्ये लिहिली जाते. परंतु, जेव्हा आपण ही Method कोणत्याही Subclass वर Call करतो, तेव्हा ती आपोआप त्या Subclass ची स्वतःची calculateSalary() Method वापरते.
*/
abstract class EmployeeX {
    String name;
    String id;

    EmployeeX(String name, String id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();

    String payslipSummary() {
        return name + "(" + id + ")" + calculateSalary();
    }
}

class FullTimeEmployee extends EmployeeX {
    double annualSalary;

    FullTimeEmployee(String name, String id, double annualSalary) {
        super(name, id);
        this.annualSalary = annualSalary;
    }

    @Override
    double calculateSalary() {
        return annualSalary / 12;
    }

}

class ContractEmployee extends EmployeeX {
    double hourlyRate;
    int hoursWorked;

    ContractEmployee(String name, String id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

public class Employee {
    public static void main(String[] args) {

        EmployeeX emp1 = new FullTimeEmployee("Nilesh", "A101", 98500);
        EmployeeX emp2 = new ContractEmployee("Saad", "A102", 500, 500);
        System.out.println(emp1.payslipSummary());
        System.out.println(emp2.payslipSummary());
    }
}
