public class LogicalOperators {

    static boolean isActiveUser(User user) {
        return user != null && user.isActive();
    }

    static class User {
        boolean isActive() {
            return true;
        }
    }

    public static void main(String[] args) {
        User missingUser = null;
        System.out.println(isActiveUser(missingUser)); // false, no crash
        // if this were written as: user.isActive() && user != null
        // it would throw a NullPointerException when user is null
    }
}

// The null check has to come first. Writing user.isActive() && user != null puts the risky call before the safety check, and short-circuiting cannot protect you if the crash happens on the left side. Always put the guard condition first.