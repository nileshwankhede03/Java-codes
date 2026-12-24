// agar same priority/phase mein 2 overloads equally applicable hain, to compiler decide nahi kar pata ki kaunsa method call kare → compile-time error: ambiguous.
public class DemoOfPriorityInOverload {
    public static void main(String[] args) {
            void show(long x) {
        System.out.println("long");
    }

    void show(double x) {
        System.out.println("double");
    }

    public static void main(String[] args) {
        Demo d = new Demo();
        d.show(10);
    }
    }
}
