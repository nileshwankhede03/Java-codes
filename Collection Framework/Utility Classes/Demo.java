import java.util.Objects;

class UserRecord {
    private final String username;
    private final String middleName; // legitimately nullable

    UserRecord(String username, String middleName) {
        this.username = username;
        this.middleName = middleName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof UserRecord))
            return false;

        UserRecord other = (UserRecord) obj;

        return Objects.equals(username, other.username) && Objects.equals(middleName, other.middleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, middleName);
    }
}

public class Demo {
    public static void main(String[] args) {

    }
}
