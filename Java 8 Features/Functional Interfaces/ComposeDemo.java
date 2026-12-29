public class ComposeDemo {
    static final class Ticket {
        private final String id;
        private final int ageHours;
        private final String queue;

        Ticket(String id, int ageHours, String queue) {
            this.id = id;
            this.ageHours = ageHours;
            this.queue = queue;
        }

        public String id() {
            return id;
        }

        public int ageHours() {
            return ageHours;
        }

        public String queue() {
            return queue;
        }

    }

    @FunctionalInterface
    interface TicketRule {
        boolean applies(Ticket t);

        // default and static methods do not count towards the one abstract method.
        default TicketRule and(TicketRule other) {
            return t -> this.applies(t) && other.applies(t);
        }

        default TicketRule negate() {
            return t -> !this.applies(t);
        }

        static TicketRule inQueue(String name) {
            return t -> t.queue().equals(name);
        }
    }

    public static void main(String[] args) {
        Ticket t = new Ticket("T-101", 26, "billing");

        TicketRule stale = x -> x.ageHours() > 8;
        TicketRule escalate = stale.and(TicketRule.inQueue("billing"));

        System.out.println("stale      " + stale.applies(t));
        System.out.println("escalate   " + escalate.applies(t));
        System.out.println("not stale  " + stale.negate().applies(t));
    }
}
