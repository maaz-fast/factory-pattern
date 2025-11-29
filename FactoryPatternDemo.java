import java.util.Arrays;
import java.util.List;

public class FactoryPatternDemo {
    // Thin wrapper class that attempts to send and prints ACK/NACK
    static class Notifier {
        public void sendNotification(NotificationType type, String recipient, String message) {
            System.out.print("Request: " + type + " -> ");
            Notification notifier = NotificationFactory.createNotification(type);
            
            if (notifier != null) {
                boolean success = notifier.send(recipient, message);
                System.out.println(success ? "ACK" : "NACK");
            } else {
                System.out.println("No such notification channel: " + type);
            }
        }
    }
    
     public static void main(String[] args) {
        // Create notifications using enum instead of strings
        Notification email = NotificationFactory.createNotification(NotificationType.EMAIL);
        Notification sms = NotificationFactory.createNotification(NotificationType.SMS);
        Notification push = NotificationFactory.createNotification(NotificationType.PUSH);

        // Test email notification
        if (email != null) {
            email.send("user@example.com", "Hello via Email!");
        }

        // Test SMS notification
        if (sms != null) {
            boolean result = sms.send("+1234567890", "Hello via SMS!");
            System.out.println("SMS sent successfully: " + result);
        }

        // Test push notification
        if (push != null) {
            push.send("device-token-123", "Hello via Push!");
        }

        // Test null handling
        Notification invalid = NotificationFactory.createNotification(null);
        System.out.println("Invalid notification is null: " + (invalid == null));
    }
    }
