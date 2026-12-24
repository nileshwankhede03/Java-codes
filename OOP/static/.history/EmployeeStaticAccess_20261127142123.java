public class EmployeeStaticAccess {
    int id;
    static int count = 0;

    static void printId() {
        System.out.println(count); // fine, count is static
        System.out.println(id);
    }
}
