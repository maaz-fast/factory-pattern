public class InAppNotification implements Notification {
    @Override
    public boolean send(String recipient, String message) {
        // Simulate sending an in-app message (recipient is userId)
        System.out.println("[INAPP] To User ID: " + recipient + " | Message: " + message);
        return true; // Always successful
    }
}