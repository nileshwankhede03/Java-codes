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

        // 1. a static method
        Function<String, String> loud = RefKinds::shout;

        // 2. A method on one particular object
        Supplier<String> thisId = t::id;

    }

}
