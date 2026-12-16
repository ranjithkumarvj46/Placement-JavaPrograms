
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    Notification(Notification n) {
        recipient = n.recipient;
        message = n.message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String r, String m,
                      String subject, boolean attachment) {
        super(r, m);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        super(e);
        subject = e.subject;
        attachment = e.attachment;
    }

    void send() {
        System.out.println("\nEMAIL");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String r, String m,
                    String phone, int limit) {
        super(r, m);
        phoneNumber = phone;
        characterLimit = limit;
    }

    SMSNotification(SMSNotification s) {
        super(s);
        phoneNumber = s.phoneNumber;
        characterLimit = s.characterLimit;
    }

    void send() {
        System.out.println("\nSMS");
        System.out.println("Phone: " + phoneNumber);

        String msg = message;

        if (msg.length() > characterLimit) {
            msg = msg.substring(0, characterLimit);
        }

        System.out.println("Message: " + msg);
    }
}

class PushNotification extends Notification {
    String deviceID;
    int priority;

    PushNotification(String r, String m,
                     String device, int priority) {
        super(r, m);
        deviceID = device;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        super(p);
        deviceID = p.deviceID;
        priority = p.priority;
    }

    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

public class Main {
    public static void main(String[] args) {
        String recipient = "Arun";
        String message = "Your order has been successfully delivered!";

        EmailNotification email =
            new EmailNotification(recipient, message,
                                  "Order Update", true);

        SMSNotification sms =
            new SMSNotification(recipient, message,
                                "9876543210", 20);

        PushNotification push =
            new PushNotification(recipient, message,
                                 "DEVICE123", 1);

        // Copy previous notifications, keeping channel details.
        EmailNotification emailCopy =
            new EmailNotification(email);

        SMSNotification smsCopy =
            new SMSNotification(sms);

        PushNotification pushCopy =
            new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
