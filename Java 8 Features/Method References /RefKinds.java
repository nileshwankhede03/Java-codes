import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class RefKinds {
    static final class Ticket {
        private final String id;
        private final int ageHours;

        Ticket(String id, int ageHours) {
            this.id = id;
            this.ageHours = ageHours;
        }

        public String id() {
            return id;
        }

        public int ageHours() {
            return ageHours;
        }

        @Override
        public String toString() {
            return "Ticket [id=" + id + ", ageHours=" + ageHours + "]";
        }

    }

    static String shout(String s) {
        return s.toUpperCase();
    }

    public static void main(String[] args) {
        Ticket t = new Ticket("T-101", 26);

        // 1. a static method;
        Function<String, String> loud = RefKinds::shout;
        System.out.println(loud.apply("billing")); // BILLING

        // 2. a method on a particular object
        Supplier<String> thisId = t::id;
        System.out.println(thisId.get()); // T-101

        // 3. a method on whichever object arrives as the argument
        Function<Ticket, String> anyId = Ticket::id;
        System.out.println(anyId.apply(new Ticket("T-104", 3))); // T-104

        // 4. a constructor
        BiFunction<String, Integer, Ticket> make = Ticket::new;
        System.out.println(make.apply("T-109", 11)); // Ticket [id=T-109, ageHours=11]

        Supplier<List<Ticket>> fresh = ArrayList::new;
        System.out.println(fresh.get()); // []
    }
}
