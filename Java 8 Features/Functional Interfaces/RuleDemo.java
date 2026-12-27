import java.util.*;

public class RuleDemo {
    static final class Ticket {
        private final String id;
        private final int ageHour;
        private final String queue;

        Ticket(String id, int ageHour, String queue) {
            this.id = id;
            this.ageHour = ageHour;
            this.queue = queue;
        }

        public String id() {
            return id;
        }

        public int ageHour() {
            return ageHour;
        }

        public String queue() {
            return queue;
        }
    }

    // one abstract method, so a lambda can stand in for the whole interface
    @FunctionalInterface
    interface TicketRule {
        boolean applies(Ticket t);
    }

    static List<Ticket> pick(List<Ticket> all, TicketRule rule) {
        List<Ticket> hits = new ArrayList<>();

        for (Ticket t : all) {
            if (rule.applies(t)) {
                hits.add(t);
            }
        }
        return hits;
    }

    public static void main(String[] args) {
        List<Ticket> open = List.of(
                new Ticket("T-101", 26, "billing"),
                new Ticket("T-104", 3, "billing"),
                new Ticket("T-109", 11, "shipping"));

        TicketRule stale = x -> x.ageHour() > 8;
        TicketRule billing = x -> x.queue().equals("billing");

        System.out.println("stale: " + pick(open, stale).size()); // 2
        System.out.println("billing: " + pick(open, billing).size()); // 2
        System.out.println("inline: " + pick(open, x -> x.id().startsWith("T-10")).size()); // 3

    }
}
