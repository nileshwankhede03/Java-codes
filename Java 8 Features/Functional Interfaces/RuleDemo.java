import java.util.*;

public class RuleDemo {
    static final class Ticket {
        private final String id;
        private final int ageHours;
        private final String queue;

        Ticket(String id, int ageHours, String queue) {
            this.id = id;
            this.ageHours = ageHours;
            this.queue = queue;
        }

        public String getId() {
            return id;
        }

        public int getAgeHours() {
            return ageHours;
        }

        public String getQueue() {
            return queue;
        }
    }

    // एक abstract method असल्यामुळे lambda संपूर्ण interface ची जागा घेऊ शकतो.
    @FunctionalInterface
    interface TicketRule {
        boolean applies(Ticket t);
    }

    static List<Ticket> pick(List<Ticket> all, TicketRule rule) {
        List<Ticket> hits = new ArrayList<>();

        for (Ticket ticket : all) {
            if (rule.applies(ticket)) {
                hits.add(ticket);
            }
        }

        return hits;
    }

    public static void main(String[] args) {
        List<Ticket> open = List.of(
                new Ticket("T-101", 26, "billing"),
                new Ticket("T-104", 3, "billing"),
                new Ticket("T-109", 11, "shipping"));

        TicketRule stale = t -> t.getAgeHours() > 8;

        TicketRule billing = t -> t.getQueue().equals("billing");

        System.out.println("stale   " + pick(open, stale).size());

        System.out.println("billing " + pick(open, billing).size());

        System.out.println("inline  " + pick(open, t -> t.getId().startsWith("T-10")).size());
    }
}
