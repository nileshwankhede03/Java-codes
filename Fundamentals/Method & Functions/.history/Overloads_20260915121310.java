public class Overloads {

    public static void show(long x) { // widening
        System.out.println("long: " + x);
    }

    public static void show(Integer x) { // boxing
        System.out.println("Integer: " + x);
    }

    public static void show(int... x) { // same as rest operator in js
        System.out.println("varargs");
    }

    public static void demoVarargs(int... var) { // same as rest operator in js
        System.out.println("length is : " + var.length);
        // for (int i : var) {
        //     System.out.println(i);
        // }
    }

    public static void main(String[] args) {
        show(5); // prints "long: 5"
        // int 5 widens to long before it is ever considered for
        // boxing to Integer or matching the varargs overload

        demoVarargs(12, 13, 14, 15, 16);
    }
}
