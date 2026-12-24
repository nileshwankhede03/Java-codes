import java.util.Objects;

public class BuiltInThrowDemo {
    static void setUsername(String username) {
        Objects.requireNonNull(username, "username cannot be null");

        if (username.isBlank()) {
            throw new IllegalArgumentException("username cannot be blank");
        }

        System.out.println("Username set to: " + username);

    }

    public static void main(String[] args) {
        setUsername("himanshu");
        setUsername("");

    }
}
