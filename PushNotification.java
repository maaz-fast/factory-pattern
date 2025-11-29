public class PushNotification implements Notification {
    @Override
    public boolean send(String recipient, String message) {
        // Simulate sending push notification
        System.out.println("[PUSH] To: " + recipient + " | Message: " + message);
        return true; // Always successful
    }
}