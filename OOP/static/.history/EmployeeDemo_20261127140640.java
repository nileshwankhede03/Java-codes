
public class EmployeeDemo {
    static int count = 0; // shared by every Employee object
    int id;

    EmployeeDemo() {
        count = count + 1;
        id = count;
    }

    public static void main(String[] args) {
        EmployeeDemo e1 = new EmployeeDemo();
        EmployeeDemo e2 = new EmployeeDemo();
        EmployeeDemo e3 = new EmployeeDemo();

        System.out.println(e1.id); // 1w
        System.out.println(e2.id); // 2
        System.out.println(e3.id); // 3

        System.out.println(EmployeeDemo.count); // 3
    }
}
