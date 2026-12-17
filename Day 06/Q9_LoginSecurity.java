class User {
    String username;
    int attempts = 0;
    boolean locked = false;
    static int limit;

    static {
        limit = 3;
        System.out.println("Security Policy Loaded");
    }

    User(String username) {
        this.username = username;
    }

    static boolean canLogin(User u) {
        return !u.locked;
    }

    void login(boolean correctPassword) {
        if (!canLogin(this)) {
            System.out.println(username + " Account Locked");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        } else {
            attempts++;
            System.out.println(username + " Wrong Password");

            if (attempts >= limit) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }
    }
}

public class Q9_LoginSecurity {
    public static void main(String[] args) {
        User u1 = new User("Ravi");
        User u2 = new User("Arun");
        User u3 = new User("Kumar");

        u1.login(true);

        u2.login(false);
        u2.login(false);

        u3.login(false);
        u3.login(false);
        u3.login(false);
        u3.login(true);
    }
}
