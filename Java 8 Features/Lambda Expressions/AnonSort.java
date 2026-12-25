import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AnonSort {

    static final class Ticket {
        private final String id;
        private final int ageHours;

        Ticket(String id, int ageHours) {
            this.id = id;
            this.ageHours = ageHours;
        }

        String getId() {
            return id;
        }

        int getAgeHours() {
            return ageHours;
        }

        @Override
        public String toString() {
            return "Ticket [id=" + id + ", ageHours=" + ageHours + "]";
        }
    }

    public static void main(String[] args) {
        List<Ticket> open = new ArrayList<>(
                List.of(
                        new Ticket("T-104", 3),
                        new Ticket("T-101", 26),
                        new Ticket("T-109", 11)));

        // System.out.println(open);
        // [Ticket [id=T-104, ageHours=3], Ticket [id=T-101, ageHours=26], Ticket
        // [id=T-109, ageHours=11]]

        // six lines of ceremony around one line of logic
        open.sort(new Comparator<Ticket>() {
            @Override
            public int compare(Ticket a, Ticket b) {
                return Integer.compare(b.getAgeHours(), a.getAgeHours());
            }
        });
        System.out.println(open);
        // [Ticket [id=T-101, ageHours=26], Ticket [id=T-109, ageHours=11], Ticket
        // [id=T-104, ageHours=3]]
    }
}
