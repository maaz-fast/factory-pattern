public class SMSNotification implements Notification {
    @Override
    public boolean send(String recipient, String message) {
        // Simulate sending SMS
        System.out.println("[SMS] To: " + recipient + " | Message: " + message);
        // Return false if phone number doesn't start with '+'
        return recipient.startsWith("+");
    }
}