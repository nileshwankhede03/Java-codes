import java.util.Objects;

public class BuiltInThrowDemo {
    static void setUsername(String username){
        Objects.requireNonNull(username,"username cannot be null");

        if(username.isBlank()){
            throw new IllegalArgumentException("username cannot be blank");
        }

        
    }
    public static void main(String[] args) {
        setUsername("himanshu");
    }
}
