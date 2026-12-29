import java.util.List;

public class GenericRule {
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
    }

    // one abstract method, with the interface itself parameterised
    @FunctionalInterface
    interface Check<T> {
        boolean test(T value);
    }

    // a primitive version, so no Integer object is created per call
    @FunctionalInterface
    interface IntCheck {
        boolean test(int value);
    }

    static <T> long count(List<T> items, Check<T> check) {
        long n = 0;
        for (T item : items) {
            if (check.test(item)) {
                n++;
            }
        }
        return n;
    }

    public static void main(String[] args) {
        List<Ticket> open = List.of(
                new Ticket("T-101", 26),
                new Ticket("T-104", 3),
                new Ticket("T-109", 11));

        Check<Ticket> stale = t -> t.ageHours() > 8;
        Check<String> billing = q -> q.equals("billing");

        System.out.println("stale tickets " + count(open, stale));
        System.out.println("billing queue " + billing.test("billing"));

        IntCheck overnight = hours -> hours > 12;
        System.out.println("26 overnight " + overnight.test(26));
    }
}
