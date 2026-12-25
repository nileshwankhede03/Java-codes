import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LambdaSort {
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

        // oldest first : the same logic, with the ceremony removed
        open.sort((a, b) -> Integer.compare(b.getAgeHours(), a.getAgeHours()));
        System.out.println("Oldest first : " + open);

        // by id, a block body with an explicit return
        open.sort((Ticket a, Ticket b) -> {
            return a.getId().compareTo(b.getId());
        });
        System.out.println("by id:         " + open);

        // one parameter, no brackets needed
        Comparator<Ticket> byAge = Comparator.comparingInt(t -> t.getAgeHours());
        open.sort(byAge);
        System.out.println("newest first:  " + open);
    }
}
// Oldest first : [Ticket [id=T-101, ageHours=26], Ticket [id=T-109, ageHours=11], Ticket [id=T-104, ageHours=3]]
// by id:         [Ticket [id=T-101, ageHours=26], Ticket [id=T-104, ageHours=3], Ticket [id=T-109, ageHours=11]]
// newest first:  [Ticket [id=T-104, ageHours=3], Ticket [id=T-109, ageHours=11], Ticket [id=T-101, ageHours=26]]