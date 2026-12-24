public class EmployeeStaticAccess {
    int id;
    static int count = 0;

    static void printId() {
        System.out.println(count); // fine, count is static
        // System.out.println(id); // will not compile, id is an instance field
    }

    static void printId(EmployeeStaticAccess emp) {
        System.out.println(emp.id); // fine, reached through an object reference
    }
}

/*
 * लक्षात ठेवा:
 * - Static Method → Directly Static Members Access करू शकते.
 * - Static Method → Instance Members Directly Access करू शकत नाही.
 * - Static Method → Object Reference वापरून Instance Members Access करू शकते.
 */