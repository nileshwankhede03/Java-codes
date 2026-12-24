import java.util.*;

class Attendee {
    String name, email;

    Attendee(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Attendee))
            return false;

        return email.equals(((Attendee) o).email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}

public class Registration {
    public static void main(String[] args) {
        Set<Attendee> attendees = new HashSet<>();

        attendees.add(new Attendee("Ana Rao", "ana@example.com"));
        attendees.add(new Attendee("A. Rao", "ana@example.com")); // same email

        System.out.println("Registered attendees: " + attendees.size()); // 1x
    }
}