class User {
    String username;
    int loginAttempts = 0;
    boolean locked = false;
    static final int MAX_ATTEMPTS;

    static {
        MAX_ATTEMPTS = 3;
        System.out.println("Security policy loaded. Maximum attempts: " + MAX_ATTEMPTS);
    }

    User(String username) {
        this.username = username;
    }

    void login(boolean correctPassword) {
        if (!canAttemptLogin(this)) {
            System.out.println(username + ": Account is locked.");
            return;
        }

        if (correctPassword) {
            System.out.println(username + ": Login successful.");
            loginAttempts = 0;
        } else {
            loginAttempts++;
            System.out.println(username + ": Incorrect password. Attempts: " + loginAttempts);
            if (loginAttempts >= MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + ": Account locked.");
            }
        }
    }

    static boolean canAttemptLogin(User user) {
        return !user.locked && user.loginAttempts < MAX_ATTEMPTS;
    }
}

public class Q9_LoginSecurity {
    public static void main(String[] args) {
        User u1 = new User("Arun");
        User u2 = new User("Bala");
        User u3 = new User("Charan");

        u1.login(true);
        u2.login(false);
        u2.login(false);
        u2.login(false);
        u2.login(true);
        u3.login(false);
        System.out.println("Can Charan try again? " + User.canAttemptLogin(u3));
    }
}
