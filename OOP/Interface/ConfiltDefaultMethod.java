/*
*If a class implements two interfaces that each declare a default method with the exact same signature, Java cannot silently pick one over the other. The implementing class must override that method itself and decide the actual behavior, or the code fails to compile.
*/
interface A {
    default void show() {
        System.out.println("Inside A interfce");
    }
}

interface B {
    default void show() {
        System.out.println("Inside B interfce");
    }
}

public class ConfiltDefaultMethod implements A, B {
    @Override
    public void show() {
        System.out.println("Inside Test");
    }

    public static void main(String[] args) {
        ConfiltDefaultMethod defaultMethod = new ConfiltDefaultMethod();
        defaultMethod.show();
    }
}
