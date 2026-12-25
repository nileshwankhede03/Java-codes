import java.util.concurrent.Callable;
import java.util.function.Supplier;

public class TargetTyping {
    public static void main(String[] args) throws Exception {
        // identical text, two different types, decided by the variable on the left
        Supplier<String> supplier = () -> "queue drained";
        Callable<String> callable = () -> "queue drained";

        System.out.println(supplier.get());
        System.out.println(callable.call());

        System.out.println(supplier.getClass().getInterfaces()[0].getSimpleName());
        System.out.println(callable.getClass().getInterfaces()[0].getSimpleName());

    }
}
