class Notification {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

// This class demonstrates overloading, not overriding.
class IncorrectEmailNotification extends Notification {
    public void sendNotification(Object message) {
        System.out.println("Overloaded method with Object: " + message);
    }
}

public class Question4 {
    static void send(Notification notification, String message) {
        notification.sendNotification(message);
    }

    public static void main(String[] args) {
        send(new EmailNotification(), "Welcome to the company");
        send(new SMSNotification(), "Meeting at 10 AM");
        send(new PushNotification(), "New update available");

        System.out.println("\nOverloading demonstration:");
        IncorrectEmailNotification incorrect = new IncorrectEmailNotification();
        incorrect.sendNotification((Object) "Hello");
        incorrect.sendNotification("Hello"); // Inherited String method is selected.
    }
}

/*
ANSWERS:
1. sendNotification(Object) does not override sendNotification(String).
   It is an overload because the parameter types differ.
2. Changing a parameter type changes the method signature. Changing only
   the return type does not create a valid overload.
3. Same method name with a different parameter list is overloading, not overriding.
4. Use exactly sendNotification(String message) to override the parent method.
5. @Override asks the compiler to verify that the method really overrides
   or implements an inherited method. It catches signature mistakes.
*/
