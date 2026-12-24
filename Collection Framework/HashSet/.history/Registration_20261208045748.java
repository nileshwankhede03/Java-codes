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

        
    }
}