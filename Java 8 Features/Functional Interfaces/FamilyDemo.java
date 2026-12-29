import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FamilyDemo {
    static final class Ticket {
        private final String id;
        private final int ageHours;

        Ticket(String id, int ageHours) {
            this.id = id;
            this.ageHours = ageHours;
        }

        String id() {
            return id;
        }

        int ageHours() {
            return ageHours;
        }

        @Override
        public String toString() {
            return "Ticket[id=" + id + ", ageHours=" + ageHours + "]";
        }
    }

    public static void main(String[] args) {
        Ticket t = new Ticket("T-101", 26);

        // the four shapes java.util.function covers, each with one abstract method
        Predicate<Ticket> stale = x -> x.ageHours() > 8;
        Function<Ticket, String> label = x -> x.id() + " (" + x.ageHours() + "h)";
        Consumer<String> log = line -> System.out.println("log: " + line);
        Supplier<Ticket> blank = () -> new Ticket("T-000", 0);
        BiFunction<Ticket, String, String> route = (x, queue) -> x.id() + " -> " + queue;

        System.out.println(stale.test(t));
        System.out.println(label.apply(t));
        log.accept(label.apply(t));
        System.out.println(blank.get());
        System.out.println(route.apply(t, "billing"));
    }
}